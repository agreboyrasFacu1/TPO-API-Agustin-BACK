package com.uade.tpo.marketplace.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.uade.tpo.marketplace.entity.ImagenProducto;
import com.uade.tpo.marketplace.entity.Producto;
import com.uade.tpo.marketplace.repository.ImagenProductoRepository;
import com.uade.tpo.marketplace.repository.ProductoRepository;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImagenProductoServiceImp implements ImagenProductoService{

    @Autowired
    private ImagenProductoRepository imagenRepo;
    @Autowired
    private ProductoRepository productoRepo;

    @Override
    public ImagenProducto saveImage(Long productoId, MultipartFile file) throws IOException {
        Producto producto = productoRepo.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        ImagenProducto imagen = new ImagenProducto(file.getBytes(), producto);
        return imagenRepo.save(imagen);
    }

    @Override
    public byte[] getImage(Long id) {
        ImagenProducto img = imagenRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Imagen no encontrada"));
        return img.getData();
    }

    @Override
    public List<byte[]> getImagesByProducto(Long productoId) {
        return imagenRepo.findByProductoId(productoId)
                .stream()
                .map(ImagenProducto::getData)
                .toList();
    }

    @Override
    public void deleteImage(Long id) {
        imagenRepo.deleteById(id);
    }
}
