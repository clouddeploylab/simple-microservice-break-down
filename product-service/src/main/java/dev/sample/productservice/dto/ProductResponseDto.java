package dev.sample.productservice.dto;


public record ProductResponseDto(
        String productId,
        String productName,
        Integer productPrice,
        String productDescription
) {
}
