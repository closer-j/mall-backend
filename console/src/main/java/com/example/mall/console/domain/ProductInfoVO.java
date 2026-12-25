package com.example.mall.console.domain;

import lombok.Data;

import java.util.List;

@Data
public class ProductInfoVO {
    private List<String> coverImages;
    private String name;
    private Float price;
    private String productDesc;
    private String specs;
    private String createTime;
    private String updateTime;
}
