package com.utp.ecommerce_backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.utp.ecommerce_backend.dto.request.ProductoRequest;
import com.utp.ecommerce_backend.dto.response.ProductoResponse;
import com.utp.ecommerce_backend.entity.Categoria;
import com.utp.ecommerce_backend.entity.Producto;
import com.utp.ecommerce_backend.repository.CategoriaRepository;
import com.utp.ecommerce_backend.repository.ProductoRepository;
import com.utp.ecommerce_backend.service.ProductoService;

import lombok.Data;

@Data
@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepo;
    private final CategoriaRepository categoriaRepo;

    public ProductoServiceImpl(ProductoRepository productoRepo,
                               CategoriaRepository categoriaRepo) {
        this.productoRepo = productoRepo;
        this.categoriaRepo = categoriaRepo;
    }

    @Override
    public List<ProductoResponse> listar() {
        return productoRepo.findAll().stream().map(p -> {
            ProductoResponse r = new ProductoResponse();
            r.id = p.getId();
            r.nombre = p.getNombre();
            r.precio = p.getPrecio();
            return r;
        }).toList();
    }

    @Override
    public ProductoResponse crear(ProductoRequest req) {
        Categoria categoria = categoriaRepo.findById(req.categoriaId)
                .orElseThrow();

        Producto p = new Producto();
        p.setNombre(req.nombre);
        p.setDescripcion(req.descripcion);
        p.setPrecio(req.precio);
        p.setStock(req.stock);
        p.setCategoria(categoria);

        p = productoRepo.save(p);

        ProductoResponse r = new ProductoResponse();
        r.id = p.getId();
        r.nombre = p.getNombre();
        r.precio = p.getPrecio();
        return r;
    }
}
