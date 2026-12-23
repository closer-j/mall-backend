package com.example.mall.module.entity;

import lombok.Data;

@Data
public class Product {
    private long id;
    private String coverImages;
    private String name;
    private float price;
    private String productDesc;
    private String specs;
    private Long createTime;
    private Long updateTime;
    private Integer isDeleted;
}
