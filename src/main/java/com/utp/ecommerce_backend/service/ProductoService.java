package com.utp.ecommerce_backend.service;

import java.util.List;

import com.utp.ecommerce_backend.dto.request.ProductoRequest;
import com.utp.ecommerce_backend.dto.response.ProductoResponse;

public interface ProductoService {
	 List<ProductoResponse> listar();
	 ProductoResponse crear(ProductoRequest request);
}
