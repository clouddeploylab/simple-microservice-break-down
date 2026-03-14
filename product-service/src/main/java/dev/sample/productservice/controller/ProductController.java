package dev.sample.userservice.controller;

import dev.sample.userservice.dto.ProductResponseDto;
import dev.sample.userservice.model.Product;
import dev.sample.userservice.service.ProductService;
import dev.sample.userservice.service.impl.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserRestController {


    private final ProductService productService;

    @GetMapping()
    public List<Product> getAllProduct(){
        return productService.getAllProduct();
    }
}