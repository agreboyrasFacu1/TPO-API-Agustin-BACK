package com.uade.tpo.marketplace.service;

import java.util.List;

import com.uade.tpo.marketplace.entity.Producto;
import com.uade.tpo.marketplace.entity.dto.ProductoDTO;
import com.uade.tpo.marketplace.entity.dto.ProductoRequest;

public interface ProductoService {
    
    Producto createProducto(String email,ProductoRequest request);
    ProductoDTO getProducto(Long id);
    List<ProductoDTO> getAllProductos();
    ProductoDTO updateProducto(Long id, ProductoRequest request);
    void deleteProducto(Long id);
    List<ProductoDTO> getProductosConStock();
    List<ProductoDTO> getProductosPorMarca(Long marcaId);
    List<ProductoDTO> getProductosPorCategoria(Long categoriaId);
}
