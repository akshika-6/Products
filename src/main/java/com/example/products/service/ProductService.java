package com.example.products.service;

import com.example.products.model.ProductModel;
import com.example.products.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }
    //create
    public ProductModel addProduct(ProductModel product){
        return repository.save(product);
    }
    // display product
    public List<ProductModel> getProducts(){
        return repository.findAll();
    }
    // update
    public ProductModel updateProduct(String id, ProductModel product){
        ProductModel existingProduct = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Product found"));

        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setDescription(product.getDescription());

        return repository.save(existingProduct);
    }
    //delete by id
    public void deleteProduct(String id){
        ProductModel existingProduct = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No Student found with id: " + id));
        repository.delete(existingProduct);
    }
}
