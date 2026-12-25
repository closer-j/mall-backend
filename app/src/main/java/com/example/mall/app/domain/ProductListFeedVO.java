package com.example.mall.app.domain;

import lombok.Data;

import java.util.List;

@Data
public class ProductListFeedVO {
    private List<ProductListVO> list;
    private Boolean isEnd;
}
