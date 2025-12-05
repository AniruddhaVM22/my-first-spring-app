package com.example.my_first_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repository;
    public Product saveProduct(Product product) {
        if (product.getPrice() < 0) {
            throw new RuntimeException("Price cannot be negative!");
        }
        return repository.save(product);
    }
    public List<Product> getAllProducts(){
        return repository.findAll();
    }
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }

}
