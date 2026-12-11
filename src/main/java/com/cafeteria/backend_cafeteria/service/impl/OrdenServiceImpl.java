package com.cafeteria.backend_cafeteria.service.impl;

import com.cafeteria.backend_cafeteria.config.security.JwtService;
import com.cafeteria.backend_cafeteria.dto.enums.EstadoOrden;
import com.cafeteria.backend_cafeteria.dto.request.CambiarEstadoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.DetalleOrdenResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.OrdenAdminResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.OrdenResponseDTO;
import com.cafeteria.backend_cafeteria.entity.*;
import com.cafeteria.backend_cafeteria.exceptions.errores.CarritoNoEncontrado;
import com.cafeteria.backend_cafeteria.exceptions.errores.ProductoNoEncontrado;
import com.cafeteria.backend_cafeteria.exceptions.errores.StockInsuficienteException;
import com.cafeteria.backend_cafeteria.repository.CarritoRepository;
import com.cafeteria.backend_cafeteria.repository.OrdenRepository;
import com.cafeteria.backend_cafeteria.repository.ProductoRepository;
import com.cafeteria.backend_cafeteria.repository.UsuarioRepository;
import com.cafeteria.backend_cafeteria.service.OrdenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class OrdenServiceImpl implements OrdenService {

    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;
    private final OrdenRepository ordenRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public OrdenResponseDTO confirmarPedido(Long carritoId) {

        Carrito carrito = carritoRepository.findById(carritoId)
                .orElseThrow(()-> new CarritoNoEncontrado("No se encontro el id del carrito"));

        if (carrito.getItemCarrito() == null || carrito.getItemCarrito().isEmpty()){
            throw new CarritoNoEncontrado("El carrito esta vacio, no se puede confirmar orden");
        }

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Orden orden = new Orden();
        orden.setFecha(LocalDateTime.now());
        orden.setEstado(EstadoOrden.PENDIENTE);
        orden.setUsuario(usuario);

        List<DetalleOrden> detalles = new ArrayList<>();
        Double totalOrden = 0.0;

        for (ItemCarrito item : carrito.getItemCarrito()){

            Producto producto = productoRepository.findById(item.getProducto().getId())
                    .orElseThrow(()-> new ProductoNoEncontrado("El producto no se ha encontrado"));

            if (producto.getStock() < item.getCantidad()){
                throw new StockInsuficienteException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);

            DetalleOrden detalle = new DetalleOrden();

            detalle.setOrden(orden);
            detalle.setProducto(producto);
            detalle.setNombreProducto(producto.getNombre());
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecio(producto.getPrecio());
            detalle.setSubtotal(item.calcularTotalItem());

            detalles.add(detalle);
            totalOrden += detalle.getSubtotal();
        }

        orden.setDetalles(detalles);
        orden.setTotal(totalOrden);

        ordenRepository.save(orden);

        carritoRepository.delete(carrito);

        return new OrdenResponseDTO(
                orden.getId(),
                orden.getFecha(),
                orden.getEstado(),
                orden.getDetalles().stream()
                        .map(de-> new DetalleOrdenResponseDTO(
                                de.getId(),
                                de.getNombreProducto(),
                                de.getPrecio(),
                                de.getCantidad(),
                                de.getSubtotal()))
                        .toList(),
                orden.getTotal());
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrdenAdminResponseDTO> obtenerOrdenes() {
        return ordenRepository.findAll()
                .stream()
                .map(o ->
                        new OrdenAdminResponseDTO(
                                o.getId(),
                                o.getFecha(),
                                o.getUsuario() != null ? o.getUsuario().getEmail() : "Anonimo",
                                o.getTotal(),
                                o.getEstado()))
                .toList();
    }

    @Override
    @Transactional
    public OrdenAdminResponseDTO editarEstadoOrden(long id, CambiarEstadoRequestDTO dto) {
        Orden orden = ordenRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("No se ha encontrado la orden a editar el estado"));

        EstadoOrden estadoActual = orden.getEstado();
        EstadoOrden nuevoEstado  = dto.estado();

        if (!estadoActual.puedeTransicionar(nuevoEstado)){
            throw new IllegalStateException("No se permite la cambiar a estado: " + nuevoEstado);
        }
        orden.setEstado(nuevoEstado);
        ordenRepository.save(orden);

        String emailCliente = orden.getUsuario() != null ? orden.getUsuario().getEmail() : "Anonimo";

        return new OrdenAdminResponseDTO(orden.getId(), orden.getFecha(), emailCliente, orden.getTotal(), orden.getEstado());
    }
}
