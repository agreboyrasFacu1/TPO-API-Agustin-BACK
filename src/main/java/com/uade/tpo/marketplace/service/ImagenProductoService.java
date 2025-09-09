package com.uade.tpo.marketplace.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.uade.tpo.marketplace.entity.ImagenProducto;
import com.uade.tpo.marketplace.repository.ImagenProductoRepository;



public interface ImagenProductoService {
    ImagenProducto saveImage(Long productoId, MultipartFile file) throws IOException;
    byte[] getImage(Long id);
    List<byte[]> getImagesByProducto(Long productoId);
    void deleteImage(Long id);

}
