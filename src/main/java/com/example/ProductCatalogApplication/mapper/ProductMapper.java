package com.example.ProductCatalogApplication.mapper;

import com.example.ProductCatalogApplication.dto.ProductDto;
import com.example.ProductCatalogApplication.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductDto productToDto(Product product){
        ProductDto productDto=ProductDto.builder()
                .id((int)product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .price(product.getPrice())
                .build();
        return productDto;
    }
}
