package dev.sample.productservice.service;

import dev.sample.productservice.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {

    List<Product> getAllProduct();
    Product createProduct(Product product);
}
