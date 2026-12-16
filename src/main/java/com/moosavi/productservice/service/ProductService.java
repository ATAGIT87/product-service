package com.moosavi.productservice.service;

import com.moosavi.productservice.entity.Product;
import com.moosavi.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

private final ProductRepository productRepository;

public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
}


public Product createProduct(Product product) {
    return productRepository.save(product);
}

public List<Product> getAllProducts() {
    return productRepository.findAll();
}

public Product getProductById(UUID id) {
    return productRepository.findById(id).orElseThrow();
}

public Product updateProduct(UUID id, Product updatedProduct) {
    Product product = productRepository.findById(id).orElseThrow();

    product.setName(updatedProduct.getName());
    product.setDescription(updatedProduct.getDescription());
    product.setPrice(updatedProduct.getPrice());
    product.setSku(updatedProduct.getSku());
    product.setStockQuantity(updatedProduct.getStockQuantity());

    return productRepository.save(product);
}

public void deleteProduct(UUID id) {
    productRepository.deleteById(id);
}

}