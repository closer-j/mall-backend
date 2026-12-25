package com.example.mall.console.domain;

import lombok.Data;

import java.util.List;

@Data
public class ProductListFeedVO {
    private List<ProductListVO> productList;
    private Long total;
    private Integer pageSize;
}
