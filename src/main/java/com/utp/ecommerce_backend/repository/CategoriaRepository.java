package com.utp.ecommerce_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.utp.ecommerce_backend.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
