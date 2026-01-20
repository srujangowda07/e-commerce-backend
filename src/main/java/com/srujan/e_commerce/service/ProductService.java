package com.srujan.e_commerce.service;

import com.srujan.e_commerce.model.Product;
import com.srujan.e_commerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void update(Product product) {
        repository.save(product);
    }
}
