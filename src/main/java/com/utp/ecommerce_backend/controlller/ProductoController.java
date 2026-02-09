package com.utp.ecommerce_backend.controlller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.utp.ecommerce_backend.dto.request.ProductoRequest;
import com.utp.ecommerce_backend.dto.response.ProductoResponse;
import com.utp.ecommerce_backend.service.ProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductoResponse> listar() {
        return service.listar();
    }

    @PostMapping
    public ProductoResponse crear(@RequestBody ProductoRequest request) {
    	System.out.println(request.categoriaId);
    	System.out.println(request.nombre);
        return service.crear(request);
        
    }
}
