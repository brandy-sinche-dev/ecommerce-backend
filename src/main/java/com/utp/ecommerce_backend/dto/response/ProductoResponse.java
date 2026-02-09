package com.utp.ecommerce_backend.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductoResponse {
    public Long id;
    public String nombre;
    public BigDecimal precio;
}

