package com.example.ProductCatalogApplication.facade;

import com.example.ProductCatalogApplication.dto.ProductDto;
import com.example.ProductCatalogApplication.dto.ProductRequestDto;
import com.example.ProductCatalogApplication.entity.Product;
import com.example.ProductCatalogApplication.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ProductFacade {
    private final ProductService productService;
    public List<ProductDto> getAll(int page_no,int page_size,String field,String sortDir) {
        return productService.getAll(page_no,page_size,field,sortDir);
    }

    public ProductDto getById(int id) {
        return productService.getById(id);
    }

    public ResponseEntity<String> addNewItem(ProductRequestDto productRequestDto) {
        return productService.addNewItem(productRequestDto);
    }

    public ResponseEntity<String> updateProduct(ProductRequestDto productRequestDto) {
        return productService.updateProduct(productRequestDto) ;
    }

    public ResponseEntity<String> deleteProduct(int id) {
        return productService.deleteProduct(id);
    }
}
