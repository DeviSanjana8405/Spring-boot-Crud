
package com.example.service;

import com.example.dto.ProductRequest;
import com.example.dto.ProductResponse;
import com.example.model.Product;
import com.example.repository.ProductRepository;
import com.example.exception.ResourceNotFoundException;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository repo;


    public ProductService(ProductRepository repo) {
        this.repo = repo;
        System.out.println("product service created");
    }
//    @PostConstruct
//    public void init(){
//    }
//    @PreDestroy
//    public void destroy(){
//    }

    public List<ProductResponse> getAll() {
        return repo.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse getById(Long id) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
        return toResponse(product);
    }


    public ProductResponse create(ProductRequest request) {
        Product product = new Product(request.getName(), request.getPrice());
        Product saved = repo.save(product);
        return toResponse(saved);
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        Product saved = repo.save(product);
        return toResponse(saved);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id " + id);
        }
        repo.deleteById(id);
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getProdId(), product.getName(), product.getPrice());
    }

//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("after properties set");
//    }
//
//    @Override
//    public void destroy() throws Exception {
//        System.out.println("destroying bean");
//    }
}
