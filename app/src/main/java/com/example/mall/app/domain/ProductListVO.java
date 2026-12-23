package com.example.mall.app.domain;

import lombok.Data;

@Data
public class ProductListVO {
    private String cover;
    private String name;
    private Float price;
    private Long productId;
}
