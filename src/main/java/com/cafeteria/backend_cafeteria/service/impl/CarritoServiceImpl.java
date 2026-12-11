package com.cafeteria.backend_cafeteria.service.impl;

import com.cafeteria.backend_cafeteria.dto.request.AgregarProductoRequestDTO;
import com.cafeteria.backend_cafeteria.dto.response.CarritoResponseDTO;
import com.cafeteria.backend_cafeteria.dto.response.ItemCarritoResponseDTO;
import com.cafeteria.backend_cafeteria.entity.Carrito;
import com.cafeteria.backend_cafeteria.entity.ItemCarrito;
import com.cafeteria.backend_cafeteria.entity.Producto;
import com.cafeteria.backend_cafeteria.exceptions.errores.CarritoNoEncontrado;
import com.cafeteria.backend_cafeteria.exceptions.errores.ProductoNoEncontrado;
import com.cafeteria.backend_cafeteria.exceptions.errores.StockInsuficienteException;
import com.cafeteria.backend_cafeteria.repository.CarritoRepository;
import com.cafeteria.backend_cafeteria.repository.ProductoRepository;
import com.cafeteria.backend_cafeteria.service.CarritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CarritoServiceImpl implements  CarritoService{

    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    @Transactional
    @Override
    public CarritoResponseDTO agregarProducto(AgregarProductoRequestDTO dto) {
        Producto producto = productoRepository.findById(dto.productoId())
                .orElseThrow(()-> new ProductoNoEncontrado("No se ha encontrado el producto"));

        if (producto.getStock() < dto.cantidad()){
            throw new StockInsuficienteException("No hay suficiente stock para: " + dto.cantidad());
        }

        Carrito carrito = Optional.ofNullable(dto.carritoId())
                .flatMap(carritoRepository::findById)
                .orElseGet(()-> {
                   Carrito nuevo = new Carrito();
                   nuevo.setFechaCreacion(LocalDateTime.now());
                   return carritoRepository.save(nuevo);
                });

        ItemCarrito itemExiste = carrito.getItemCarrito().stream()
                .filter(i -> i.getProducto().getId().equals(producto.getId()))
                .findFirst()
                .orElse(null);


        if (itemExiste != null){
             itemExiste.setCantidad(itemExiste.getCantidad() + dto.cantidad());
        } else {
            ItemCarrito item = new ItemCarrito();
            item.setCarrito(carrito);
            item.setProducto(producto);
            item.setCantidad(dto.cantidad());

            carrito.getItemCarrito().add(item);
        }

        carritoRepository.save(carrito);

        return new CarritoResponseDTO(carrito.getId(), carrito.getItemCarrito()
                .stream()
                .map(item -> new ItemCarritoResponseDTO(
                        item.getId(),
                        item.getProducto().getId(),
                        item.getProducto().getNombre(),
                        item.getProducto().getPrecio(),
                        item.getCantidad(),
                        item.calcularTotalItem())).toList(),
                carrito.calcularSubTotal());

    }

    @Override
    public CarritoResponseDTO obtenerCarritoId(Long carritoId) {
        Carrito carrito = carritoRepository.findById(carritoId).orElseThrow(
                ()-> new CarritoNoEncontrado("No se ha encontrado el carrito con el id: " + carritoId)
        );

        return new CarritoResponseDTO(carrito.getId(), carrito.getItemCarrito()
                .stream()
                .map(item -> new ItemCarritoResponseDTO(
                        item.getId(),
                        item.getProducto().getId(),
                        item.getProducto().getNombre(),
                        item.getProducto().getPrecio(),
                        item.getCantidad(),
                        item.calcularTotalItem())).toList(),
                carrito.calcularSubTotal());
    }
}
