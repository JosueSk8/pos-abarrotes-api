# API del Sistema de Punto de Venta - Abarrotes La Esperanza

Segundo avance del proyecto. API REST con Spring Boot 4.1.1, Java 17, Maven, PostgreSQL (Supabase),
Swagger UI (Springdoc 3.1.1) y envío de correos por SMTP.

## Qué incluye

| Módulo | Endpoints |
|---|---|
| CRUD de 8 entidades | `/api/categorias`, `/api/proveedores`, `/api/productos`, `/api/clientes`, `/api/empleados`, `/api/metodos-pago`, `/api/ventas`, `/api/detalles-venta` |
| Registro de venta completa | `POST /api/ventas/registrar` (valida stock, calcula IVA, descuenta inventario y envía el ticket por correo) |
| Gestión de archivos | `POST /api/archivos`, `GET /api/archivos`, `GET /api/archivos/{id}`, `GET /api/archivos/{id}/descargar`, `DELETE /api/archivos/{id}` |
| Correo electrónico | `POST /api/correos/enviar` (adjunto opcional) |
| Extras | `GET /api/productos/stock-bajo`, `GET /api/detalles-venta/venta/{idVenta}`, `GET /api/estado` |

Documentación: `/swagger-ui.html` (JSON en `/v3/api-docs`).

## Estructura

```
src/main/java/com/ipn/mx/posabarrotes
  controlador/   endpoints REST con su documentación Swagger
  servicio/      lógica de negocio (CRUD genérico, registro de ventas, correo, archivos)
  modelo/
    entidades/   entidades JPA con validaciones
    dao/         repositorios Spring Data
  dto/           objetos de petición y respuesta
  excepciones/   manejo central de errores (400, 404, 409, 413, 500)
  config/        información general de OpenAPI
db/script_pos_abarrotes_postgres.sql   DDL + datos de prueba para Supabase
Dockerfile                             imagen para desplegar en Render
```

## Variables de entorno

| Variable | Para qué sirve | Ejemplo |
|---|---|---|
| `DB_URL` | URL JDBC de Supabase (Session pooler) | `jdbc:postgresql://aws-0-xx.pooler.supabase.com:5432/postgres?sslmode=require` |
| `DB_USER` | Usuario de la base | `postgres.abcdefghijklmnop` |
| `DB_PASSWORD` | Contraseña de la base | (la que elegiste en Supabase) |
| `SMTP_HOST` | Servidor SMTP | `sandbox.smtp.mailtrap.io` (por defecto `smtp.gmail.com`) |
| `SMTP_PORT` | Puerto SMTP | `2525` (por defecto `587`) |
| `SMTP_USER` / `SMTP_PASSWORD` | Credenciales del SMTP | las que muestra Mailtrap |
| `MAIL_FROM` | Remitente (opcional; por defecto `SMTP_USER`) | `tienda@abarrotes.com` |
| `PORT` | Puerto HTTP (Render lo asigna solo) | `8080` |

## 1. Base de datos en Supabase

1. Crea un proyecto en <https://supabase.com> (guarda la contraseña de la base de datos).
2. Entra a **SQL Editor → New query**, pega el contenido de `db/script_pos_abarrotes_postgres.sql` y pulsa **Run**.
   La última consulta muestra el número de registros por tabla (9 tablas).
3. Pulsa **Connect** (parte superior) y copia los datos del **Session pooler**: host, puerto `5432`
   y usuario `postgres.<PROJECT-REF>`. Con ellos arma `DB_URL`, `DB_USER` y `DB_PASSWORD`.

> Se usa el *Session pooler* porque la conexión directa de Supabase es IPv6 y Render no soporta IPv6.

## 2. Ejecutar en local (PowerShell)

```powershell
$env:DB_URL="jdbc:postgresql://HOST_DEL_POOLER:5432/postgres?sslmode=require"
$env:DB_USER="postgres.TU_PROJECT_REF"
$env:DB_PASSWORD="TU_PASSWORD"
$env:SMTP_HOST="sandbox.smtp.mailtrap.io"
$env:SMTP_PORT="2525"
$env:SMTP_USER="USUARIO_DE_MAILTRAP"
$env:SMTP_PASSWORD="PASSWORD_DE_MAILTRAP"
$env:MAIL_FROM="tienda@abarrotes.com"
.\mvnw.cmd spring-boot:run
```

Abre <http://localhost:8080/swagger-ui.html>.

## 3. Correo de prueba con Mailtrap

1. Crea una cuenta en <https://mailtrap.io> y entra a **Email Testing → Inboxes → My Inbox**.
2. En **SMTP Settings** copia host, puerto, usuario y contraseña. Usa el puerto **2525**.
3. Todo correo que envíe el API aparece en esa bandeja de Mailtrap, con su adjunto.

## 4. Despliegue en Render

1. Sube el proyecto a un repositorio de GitHub (`git init`, commits, `git push`).
2. En <https://render.com> elige **New → Web Service** y conecta el repositorio.
3. **Runtime: Docker**, **Instance type: Free**. Render usa el `Dockerfile` del proyecto.
4. En **Environment** agrega las variables de la tabla de arriba (no pongas `PORT`).
5. En **Advanced → Health Check Path** escribe `/api/estado`.
6. Cuando termine el despliegue, abre `https://TU-SERVICIO.onrender.com/swagger-ui.html`.

> En el plan gratuito el servicio se duerme tras 15 minutos sin uso; la primera petición después de
> dormir puede tardar cerca de un minuto. Despiértalo antes de la revisión.

## 5. Pruebas rápidas (curl.exe en PowerShell)

```powershell
# Listar productos
curl.exe https://TU-SERVICIO.onrender.com/api/productos

# Registrar una venta (descuenta stock y envía el ticket al correo del cliente)
curl.exe -X POST https://TU-SERVICIO.onrender.com/api/ventas/registrar `
  -H "Content-Type: application/json" `
  -d '{\"idCliente\":1,\"idEmpleado\":2,\"idMetodoPago\":1,\"productos\":[{\"idProducto\":1,\"cantidad\":2},{\"idProducto\":4,\"cantidad\":1}]}'

# Subir un archivo asociado al producto 1
curl.exe -X POST https://TU-SERVICIO.onrender.com/api/archivos -F "archivo=@C:\ruta\foto.png" -F "idProducto=1"

# Enviar un correo con adjunto
curl.exe -X POST https://TU-SERVICIO.onrender.com/api/correos/enviar `
  -F "destinatario=alguien@gmail.com" -F "asunto=Prueba" -F "mensaje=Hola" -F "archivo=@C:\ruta\lista.pdf"
```

## Notas

- El API no tiene autenticación en este avance (el login y los roles se desarrollan en avances posteriores),
  por lo que no hay usuario ni contraseña de API que entregar.
- Los archivos se guardan dentro de la base de datos (columna `bytea`, máximo 5 MB por archivo).
- Si el correo del ticket falla, la venta **no** se cancela: la respuesta indica `correoEnviado: false` y el motivo.
