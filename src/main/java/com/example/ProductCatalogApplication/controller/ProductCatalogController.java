package com.example.ProductCatalogApplication.controller;

import com.example.ProductCatalogApplication.dto.ProductDto;
import com.example.ProductCatalogApplication.dto.ProductRequestDto;
import com.example.ProductCatalogApplication.entity.Product;
import com.example.ProductCatalogApplication.facade.ProductFacade;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductCatalogController {
    private final ProductFacade productFacade;
    @GetMapping("/all")
    public List<ProductDto> getAllProduct(@RequestParam(defaultValue = "1") int page_no,
                                          @RequestParam(defaultValue = "5") int page_size,
                                          @RequestParam(defaultValue = "id") String field,
                                          @RequestParam(defaultValue = "asc") String sortDir){
        return productFacade.getAll(page_no,page_size,field,sortDir);
    }
    @GetMapping("/byid/{id}")
    public ProductDto getById(@PathVariable int id){
        System.out.println(id);
        return productFacade.getById(id);
    }
    @PostMapping("/add")
    public ResponseEntity<String> addNewProduct(@RequestBody ProductRequestDto productRequestDto){
        return productFacade.addNewItem(productRequestDto);
    }
    @PutMapping("/update")
    public ResponseEntity<String> updateProduct(@RequestBody ProductRequestDto productRequestDto){
        return productFacade.updateProduct(productRequestDto);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){
        return productFacade.deleteProduct(id);
    }

}
