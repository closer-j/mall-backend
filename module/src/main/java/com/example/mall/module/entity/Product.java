package com.example.mall.module.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Product {
    private Long id;
    private String coverImages;
    private String name;
    private BigDecimal price;
    private String productDesc;
    private String specs;
    private Long createTime;
    private Long updateTime;
    private Integer isDeleted;
}
