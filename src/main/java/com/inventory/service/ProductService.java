package com.inventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.model.Product;
import com.inventory.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public void addProduct(Product product) {
        repository.save(product);
    }

    public String sellProduct(Long id, int sellQty) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (sellQty <= 0) {
            throw new RuntimeException("Invalid quantity");
        }

        if (product.getQuantity() < sellQty) {
            throw new RuntimeException("Not enough stock available");
        }

        product.setQuantity(product.getQuantity() - sellQty);
        repository.save(product);

        if (product.getQuantity() <= product.getMinStock()) {
            return "⚠ LOW STOCK ALERT: " + product.getName()
                    + " remaining = " + product.getQuantity();
        }

        return "Product sold successfully";
    }
}
