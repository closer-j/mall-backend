package com.example.mall.app.controller;

import com.example.mall.app.domain.ProductInfoVO;
import com.example.mall.app.domain.ProductListFeedVO;
import com.example.mall.app.domain.ProductListVO;
import com.example.mall.module.entity.Product;
import com.example.mall.module.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class ProductController {
    @Autowired
    private ProductService productService;

    @RequestMapping("/product/list")
    public ProductListFeedVO getAll(@RequestParam("page") Integer page) {
        int pageSize = 10;
        List<Product> productList = productService.getAll(page, pageSize);
        ProductListFeedVO productListFeedVO = new ProductListFeedVO();
        if (productList.size() > pageSize) {
            productList = productList.subList(0, pageSize);
            productListFeedVO.setIsEnd(false);
        } else {
            productListFeedVO.setIsEnd(true);
        }
        List<ProductListVO> productListVOList = new ArrayList<>();
        for (Product product : productList) {
            String coverImages = product.getCoverImages();
            String cover = coverImages.split("\\$")[0];
            ProductListVO productListVO = new ProductListVO();
            productListVO.setCover(cover);
            productListVO.setName(product.getName());
            productListVO.setPrice(product.getPrice().floatValue());
            productListVO.setProductId(product.getId());
            productListVOList.add(productListVO);
        }
        productListFeedVO.setList(productListVOList);
        return productListFeedVO;
    }

    @RequestMapping("/product/info")
    public ProductInfoVO getById(@RequestParam("productId") Long id) {
        Product product = productService.getById(id);
        if (product == null) {
            return null;
        }
        List<String> list = Arrays.stream(product.getCoverImages().split("\\$")).toList();
        ProductInfoVO productInfoVO = new ProductInfoVO();
        productInfoVO.setCoverImages(list);
        productInfoVO.setName(product.getName());
        productInfoVO.setPrice(product.getPrice().floatValue());
        productInfoVO.setProductDesc(product.getProductDesc());
        productInfoVO.setSpecs(product.getSpecs());
        return productInfoVO;
    }
}
