package com.example.springjpatamerlan.controller;

import com.example.springjpatamerlan.model.Category;
import com.example.springjpatamerlan.model.Product;
import com.example.springjpatamerlan.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.example.springjpatamerlan.repository.ProductRepository;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll(); // select * from products
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable int id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }


    @PostMapping()
    public Product create(@RequestBody Product product, @RequestParam int categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        product.setCategory(category);
        productRepository.save(product);
        return product;
    }

    @PutMapping
    public Product update(@RequestBody Product updatingProduct, @RequestParam int id) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        existingProduct.setName(updatingProduct.getName());
        existingProduct.setPrice(updatingProduct.getPrice());
        productRepository.save(existingProduct);
        return existingProduct;
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable int id) {
        productRepository.deleteById(id);
    }
}
