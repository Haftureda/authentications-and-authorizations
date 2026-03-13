package com.haftu.resource_server.controller;

import com.haftu.resource_server.model.Product;
import com.haftu.resource_server.model.UpdateResult;
import com.haftu.resource_server.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    // PUBLIC
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    // PUBLIC
    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {

        Product getProduct = service.getById(id);
        if (getProduct == null) {
            // Returns HTTP 404 with an empty body
            return ResponseEntity.notFound().build();
        }
        // Returns HTTP 200 with the Product object
        return ResponseEntity.ok(getProduct);
    }

    // PUBLIC
    @GetMapping("/barcode/{barcode}")
    public ResponseEntity<Product> getByBarcode(@PathVariable String barcode) {

        Product getProduct = service.getByBarcode(barcode);
        if (getProduct == null) {
            // Returns HTTP 404 with an empty body
            return ResponseEntity.notFound().build();
        }

        // Returns HTTP 200 with the Product object
        return ResponseEntity.ok(getProduct);
    }

    // PROTECTED
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }

    // PROTECTED
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product updated) {
        UpdateResult result = service.update(id, updated);
        if (result == null) return ResponseEntity.badRequest().build();

        if (!result.exists()) {
            return ResponseEntity.notFound().build();// not found
        }
        return ResponseEntity.ok(result.product()); // 200
    }
    // PROTECTED
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}