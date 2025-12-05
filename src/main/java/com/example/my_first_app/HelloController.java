package com.example.my_first_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {

    @Autowired
    private ProductService service;

    @GetMapping("/hello")
    public String sayHi(){
        return "I am Lokesh!!";
    }
    @GetMapping("/laptop")  // New endpoint
    public Product getProduct() {
        // We are creating a Java Object here
        Product myLaptop = new Product("Gaming Laptop", 999.99);

        // We return the Object directly!
        return myLaptop;
    }

    @GetMapping("/greet")
    public String greetUser(@RequestParam String name) {
        // "name" comes from the URL ?name=...
        return "Hello, " + name + "! Nice to meet you.";
    }

    @GetMapping("/square/{number}")
    public int squareNumber(@PathVariable int number){
        return number * number;
    }
    @PostMapping("/products")
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        try {
            Product savedProduct = service.saveProduct(product);
            return ResponseEntity.ok(savedProduct);
        }
        catch (RuntimeException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }

    }

    @GetMapping("/products")
    public List<Product> getProducts() {
        return service.getAllProducts();
    }
    // 1. New Annotation: DELETE
    @DeleteMapping("/products/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {

        service.deleteProduct(id); // 2. Call the service

        return ResponseEntity.ok("Product deleted successfully");
    }


}
