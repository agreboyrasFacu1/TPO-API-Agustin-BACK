package com.uade.tpo.marketplace.service;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uade.tpo.marketplace.entity.Category;
import com.uade.tpo.marketplace.entity.Marca;
import com.uade.tpo.marketplace.entity.Producto;
import com.uade.tpo.marketplace.entity.Role;
import com.uade.tpo.marketplace.entity.Usuario;
import com.uade.tpo.marketplace.entity.dto.ProductoDTO;
import com.uade.tpo.marketplace.entity.dto.ProductoRequest;
import com.uade.tpo.marketplace.entity.mappers.ProductoMapper;
import com.uade.tpo.marketplace.repository.CategoryRepository;
import com.uade.tpo.marketplace.repository.ItemOrdenRepository;
import com.uade.tpo.marketplace.repository.MarcaRepository;
import com.uade.tpo.marketplace.repository.ProductoRepository;
import com.uade.tpo.marketplace.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServiceImp implements ProductoService {

    private final ProductoRepository productoRepo;
    private final MarcaRepository marcaRepo;
    private final CategoryRepository categoriaRepo;
    private final UsuarioRepository usuarioRepository;
    private final ItemOrdenRepository itemOrdenRepository;
    
    @Override
    public Producto createProducto(String emailUsuario, ProductoRequest request) {
        // Buscamos al usuario logueado
        Usuario vendedor = usuarioRepository.findByEmail(emailUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + emailUsuario));

        // Validamos que el usuario sea VENDEDOR
        if (!(vendedor.getRol() == Role.ADMIN || vendedor.getRol() == Role.VENDEDOR)) {
            throw new RuntimeException("Solo un vendedor o admin puede crear productos");
        }

        Category categoria = categoriaRepo.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        Marca marca = marcaRepo.findById(request.getMarcaId())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));

        Producto p = new Producto(
                vendedor,
                request.getNombre(),
                request.getDescripcion(),
                request.getPrecio(),
                request.getStock(),
                request.getActivo(),
                categoria,
                marca,
                new Date(),
                new Date(),
                request.getDescuento()
        );

        return productoRepo.save(p);
    }

    @Override
    public ProductoDTO getProducto(Long id) {
        return productoRepo.findById(id)
                .map(ProductoMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id " + id));
    }

    @Override
    public List<ProductoDTO> getAllProductos() {
        return productoRepo.findAll().stream()
                .map(ProductoMapper::toDTO)
                .toList();
    }

    @Override
    public ProductoDTO updateProducto(Long id, ProductoRequest request) {
        Producto p = productoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id " + id));

        Marca marca = marcaRepo.findById(request.getMarcaId())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
        Category categoria = categoriaRepo.findById(request.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Categoria no encontrada"));

        p.setNombre(request.getNombre());
        p.setDescripcion(request.getDescripcion());
        p.setPrecio(request.getPrecio());
        p.setStock(request.getStock());
        p.setActivo(request.getActivo());
        p.setDescuento(request.getDescuento());
        p.setMarca(marca);
        p.setCategoria(categoria);
        p.setFechaActualizacion(new Date());

        return ProductoMapper.toDTO(productoRepo.save(p));
    }

    @Override
    public void deleteProducto(Long id) {
        if (!productoRepo.existsById(id)) {
            throw new RuntimeException("Producto no encontrado con id " + id);
        }
        boolean tieneItems = itemOrdenRepository.existsByProductoId(id);
        if (tieneItems) {
            throw new RuntimeException(
                "No se puede eliminar el producto: tiene items de orden asociados."
            );
        }
        productoRepo.deleteById(id);
    }

    @Override
    public List<ProductoDTO> getProductosConStock() {
        return productoRepo.findByStockGreaterThan(0).stream()
                .map(ProductoMapper::toDTO)
                .toList();
    }

    @Override
    public List<ProductoDTO> getProductosPorMarca(Long marcaId) {
        return productoRepo.findByMarca_Id(marcaId).stream()
                .map(ProductoMapper::toDTO)
                .toList();
    }

    @Override
    public List<ProductoDTO> getProductosPorCategoria(Long categoriaId) {
        return productoRepo.findByCategoria_Id(categoriaId).stream()
                .map(ProductoMapper::toDTO)
                .toList();
    }
}
