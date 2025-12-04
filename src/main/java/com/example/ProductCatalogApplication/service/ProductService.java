package com.example.ProductCatalogApplication.service;

import com.example.ProductCatalogApplication.ResponceMessage.ProductResponseMessage;
import com.example.ProductCatalogApplication.dto.ProductDto;
import com.example.ProductCatalogApplication.dto.ProductRequestDto;
import com.example.ProductCatalogApplication.entity.Product;
import com.example.ProductCatalogApplication.exception.NotFoundException;
import com.example.ProductCatalogApplication.mapper.ProductMapper;
import com.example.ProductCatalogApplication.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    public  List<ProductDto> getAll(int page_no,int page_size,String field,String sortDir) {
        Sort sort=null;
        if(sortDir.equalsIgnoreCase("ASC")){
            sort=Sort.by(field).ascending();
        }else{
            sort=Sort.by(field).descending();
        }
        Pageable pageable= PageRequest.of(page_no-1,page_size,sort);
        List<Product> allProduct=productRepository.findAll(pageable).getContent();

        List<ProductDto> products= allProduct.stream().map(p-> productMapper.productToDto(p)).collect(Collectors.toList());
        return products;
    }
    @Cacheable(key = "#id",cacheNames = "product")
    public ProductDto getById(int id) {
        Product product=productRepository.findById(id).orElseThrow(()->new NotFoundException(ProductResponseMessage.ITEM_NOT_FOUND));
        ProductDto item=productMapper.productToDto(product);
        return item;
    }
    @CachePut(key = "#id",cacheNames = "products")
    public ResponseEntity<String> addNewItem(ProductRequestDto productRequestDto) {
        Product product=Product.builder()
                .name(productRequestDto.getName())
                .category(productRequestDto.getCategory())
                .price(productRequestDto.getPrice())
                .rating(productRequestDto.getRating()).build();
        productRepository.save(product);
        return new ResponseEntity<>(ProductResponseMessage.ITEM_ADDED, HttpStatus.OK);
    }
    @CachePut(key = "#id",cacheNames = "products")
    public ResponseEntity<String> updateProduct(ProductRequestDto productRequestDto) {
        Optional<Product> validateProduct=productRepository.findById(productRequestDto.getId());
        if(validateProduct.isEmpty()){
            throw new NotFoundException(ProductResponseMessage.INVALID_UPDATE);
        }
        Product updatedProduct=Product.builder()
                .id(productRequestDto.getId())
                .name(productRequestDto.getName())
                .category(productRequestDto.getCategory())
                .price(productRequestDto.getPrice())
                .rating(productRequestDto.getRating())
                .build();
        productRepository.save(updatedProduct);
        return new ResponseEntity<>(ProductResponseMessage.ITEM_UPDATED,HttpStatus.OK);
    }
    @CacheEvict(key = "#id",cacheNames = "products")
    public ResponseEntity<String> deleteProduct(int id) {
        Optional<Product> product=productRepository.findById(id);
        if(product.isEmpty()){
            throw new NotFoundException(ProductResponseMessage.ITEM_NOT_FOUND);
        }
        productRepository.deleteById(id);
        return new ResponseEntity<>(ProductResponseMessage.ITEM_DELETED,HttpStatus.OK);
    }
}
