package com.example.products.controller;

import com.example.products.model.ProductModel;
import com.example.products.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service){
        this.service = service;
    }
    // Create
    @PostMapping("/add-Product")
    public ProductModel addProduct(@Valid @RequestBody ProductModel product){
        return service.addProduct(product);
    }
    // display product
    @GetMapping("/products")
    public List<ProductModel> getProducts(){
        return service.getProducts();
    }
    @PutMapping("/update/{id}")
    public ProductModel updateProduct(@PathVariable String id, @RequestBody ProductModel product){
        return service.updateProduct(id,product);
    }
    // delete
    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable String id){
        service.deleteProduct(id);
        return "Product delete successfully";
    }
}
