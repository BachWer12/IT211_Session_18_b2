package org.example.b2.service;

import lombok.RequiredArgsConstructor;
import org.example.b2.entity.Product;
import org.example.b2.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    public List<Product> findAll() {
        return productRepository.findAll();
    }
    public Product save(Product product) {
        return productRepository.save(product);
    }
    public Product update(Long id,Product product) {
        Product p=productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        p.setName(product.getName());
        p.setPrice(product.getPrice());
        p.setDescription(product.getDescription());
        p.setToppings(product.getToppings());
        return productRepository.save(p);
    }
    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}
