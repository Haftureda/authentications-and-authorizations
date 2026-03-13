package com.haftu.resource_server.service;

import com.haftu.resource_server.model.Product;
import com.haftu.resource_server.model.UpdateResult;
import com.haftu.resource_server.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private static final Logger logger = LoggerFactory.getLogger(ProductService.class);
    private final ProductRepository repository;

    public List<Product> getAll() {
        return repository.findAll();
    }

    public Product getById(Long id) {
        return repository.findById(id).orElseGet(() -> {
            logger.warn("Product with ID {} not found", id);
            return null;
        });
    }

    public Product getByBarcode(String barcode) {
        return repository.findByBarcode(barcode)
                .orElseGet(() -> {
                    logger.warn("Product with barcode {} not found", barcode);
                    return null;
                });
    }

    @Transactional
    public Product create(Product product) {
        return repository.save(product);
    }

    @Transactional
    public UpdateResult update(Long id, Product updated) {

        if (updated == null) {
            logger.warn("Payload cannot be null");
            return null;
        }
        // Check once and perform the logic
        return repository.findById(id)
                .map(existing -> {
                    // Case : Exists (Update)
                    existing.setName(updated.getName());
                    existing.setBarcode(updated.getBarcode());
                    existing.setExpireDate(updated.getExpireDate());
                    return new UpdateResult(repository.save(existing), true);
                })
                .orElseGet(() -> {
                    // Case : Not Found (Create)
                    return new UpdateResult(updated, false);
                });
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}