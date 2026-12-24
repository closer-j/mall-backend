package com.example.mall.console.controller;

import com.example.mall.module.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
    @Autowired
    private ProductService productService;

    @RequestMapping("/product/create")
    public String create(@RequestParam("coverImages") String coverImages, @RequestParam("name") String name,
                         @RequestParam("price") Float price, @RequestParam("productDesc") String productDesc,
                         @RequestParam("specs") String specs) {
        Long productId = productService.create(coverImages, name, price, productDesc, specs);
        return productId != null && productId > 0 ? "自增id是：" + productId : "失败";
    }

    @RequestMapping("/product/update")
    public String update(@RequestParam("productId") Long productId, @RequestParam("coverImages") String coverImages, @RequestParam("name") String name,
                         @RequestParam("price") Float price, @RequestParam("productDesc") String productDesc,
                         @RequestParam("specs") String specs) {
        return 1 == productService.update(productId, coverImages, name, price, productDesc, specs) ? "成功" : "失败";
    }

    @RequestMapping("/product/delete")
    public String delete(@RequestParam("productId") Long productId) {
        return 1 == productService.delete(productId) ? "成功" : "失败";
    }
}
