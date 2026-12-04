package com.ipn.mx.posabarrotes.servicio;

import com.ipn.mx.posabarrotes.dto.ItemVentaRequest;
import com.ipn.mx.posabarrotes.dto.RegistroVentaRequest;
import com.ipn.mx.posabarrotes.dto.ResumenVenta;
import com.ipn.mx.posabarrotes.excepciones.RecursoNoEncontradoException;
import com.ipn.mx.posabarrotes.excepciones.ReglaNegocioException;
import com.ipn.mx.posabarrotes.modelo.dao.ClienteDAO;
import com.ipn.mx.posabarrotes.modelo.dao.DetalleVentaDAO;
import com.ipn.mx.posabarrotes.modelo.dao.EmpleadoDAO;
import com.ipn.mx.posabarrotes.modelo.dao.MetodoPagoDAO;
import com.ipn.mx.posabarrotes.modelo.dao.ProductoDAO;
import com.ipn.mx.posabarrotes.modelo.dao.VentaDAO;
import com.ipn.mx.posabarrotes.modelo.entidades.Cliente;
import com.ipn.mx.posabarrotes.modelo.entidades.DetalleVenta;
import com.ipn.mx.posabarrotes.modelo.entidades.Empleado;
import com.ipn.mx.posabarrotes.modelo.entidades.MetodoPago;
import com.ipn.mx.posabarrotes.modelo.entidades.Producto;
import com.ipn.mx.posabarrotes.modelo.entidades.Venta;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Registra una venta completa: valida existencias, calcula subtotal, IVA y total,
 * guarda el encabezado y los renglones y descuenta el inventario, todo en una sola transacción.
 */
@Service
public class VentaRegistroService {

    private final VentaDAO ventaDAO;
    private final DetalleVentaDAO detalleDAO;
    private final ProductoDAO productoDAO;
    private final ClienteDAO clienteDAO;
    private final EmpleadoDAO empleadoDAO;
    private final MetodoPagoDAO metodoPagoDAO;
    private final BigDecimal tasaIva;

    public VentaRegistroService(VentaDAO ventaDAO, DetalleVentaDAO detalleDAO, ProductoDAO productoDAO,
                                ClienteDAO clienteDAO, EmpleadoDAO empleadoDAO, MetodoPagoDAO metodoPagoDAO,
                                @Value("${pos.iva:0.16}") BigDecimal tasaIva) {
        this.ventaDAO = ventaDAO;
        this.detalleDAO = detalleDAO;
        this.productoDAO = productoDAO;
        this.clienteDAO = clienteDAO;
        this.empleadoDAO = empleadoDAO;
        this.metodoPagoDAO = metodoPagoDAO;
        this.tasaIva = tasaIva;
    }

    @Transactional
    public ResumenVenta registrar(RegistroVentaRequest solicitud) {
        Empleado empleado = empleadoDAO.findById(solicitud.getIdEmpleado())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el empleado con id " + solicitud.getIdEmpleado()));
        MetodoPago metodoPago = metodoPagoDAO.findById(solicitud.getIdMetodoPago())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró el método de pago con id " + solicitud.getIdMetodoPago()));
        Cliente cliente = null;
        if (solicitud.getIdCliente() != null) {
            cliente = clienteDAO.findById(solicitud.getIdCliente())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "No se encontró el cliente con id " + solicitud.getIdCliente()));
        }

        BigDecimal subtotal = BigDecimal.ZERO;
        List<DetalleVenta> detalles = new ArrayList<>();

        for (ItemVentaRequest item : solicitud.getProductos()) {
            Producto producto = productoDAO.findById(item.getIdProducto())
                    .orElseThrow(() -> new RecursoNoEncontradoException(
                            "No se encontró el producto con id " + item.getIdProducto()));

            if (producto.getStockActual() < item.getCantidad()) {
                throw new ReglaNegocioException("Stock insuficiente de '" + producto.getNombre()
                        + "' (disponible: " + producto.getStockActual() + ", solicitado: " + item.getCantidad() + ")");
            }
            producto.setStockActual(producto.getStockActual() - item.getCantidad());
            productoDAO.save(producto);

            BigDecimal importe = producto.getPrecioVenta()
                    .multiply(BigDecimal.valueOf(item.getCantidad()))
                    .setScale(2, RoundingMode.HALF_UP);

            DetalleVenta detalle = new DetalleVenta();
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(producto.getPrecioVenta());
            detalle.setSubtotal(importe);
            detalles.add(detalle);

            subtotal = subtotal.add(importe);
        }

        BigDecimal iva = subtotal.multiply(tasaIva).setScale(2, RoundingMode.HALF_UP);

        Venta venta = new Venta();
        venta.setFechaVenta(LocalDateTime.now());
        venta.setCliente(cliente);
        venta.setEmpleado(empleado);
        venta.setMetodoPago(metodoPago);
        venta.setSubtotal(subtotal);
        venta.setIva(iva);
        venta.setTotal(subtotal.add(iva));
        ventaDAO.save(venta);

        for (DetalleVenta detalle : detalles) {
            detalle.setVenta(venta);
        }
        detalleDAO.saveAll(detalles);

        return new ResumenVenta(venta, detalles, false, null);
    }
}
