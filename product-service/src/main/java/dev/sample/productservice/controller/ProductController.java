package dev.sample.productservice.controller;

import dev.sample.productservice.model.Product;
import dev.sample.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {


    private final ProductService productService;

    @GetMapping()
    public List<Product> getAllProduct(){
        return productService.getAllProduct();
    }


    @PostMapping()
    public Product createProduct(@RequestBody Product product){
        return productService.createProduct(product);
    }
}