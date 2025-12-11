package com.github.vinizx3.meu_projeto.repository;

import com.github.vinizx3.meu_projeto.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByName(String name);
}
