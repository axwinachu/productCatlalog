package com.example.ProductCatalogApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequestDto  {
    private int id;
    private String name;
    private String category;
    private long price;
    private long rating;
}
