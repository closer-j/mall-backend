package com.example.mall.console.controller;

import com.example.mall.console.domain.ProductInfoVO;
import com.example.mall.console.domain.ProductListFeedVO;
import com.example.mall.console.domain.ProductListVO;
import com.example.mall.module.entity.Product;
import com.example.mall.module.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.text.SimpleDateFormat;
import java.util.*;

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

    @RequestMapping("/product/consoleList")
    public ProductListFeedVO consoleList(@RequestParam("page") Integer page) {
        int pageSize = 10;
        List<Product> list = productService.consoleList(page, pageSize);
        Long total = productService.countValid();
        List<ProductListVO> listVOList = new ArrayList<>();
        ProductListFeedVO productListFeedVO = new ProductListFeedVO();
        for (Product product : list) {
            ProductListVO productListVO = new ProductListVO();
            productListVO.setCover(product.getCoverImages().split("\\$")[0]);
            productListVO.setName(product.getName());
            productListVO.setPrice(product.getPrice().floatValue());
            productListVO.setProductId(product.getId());
            listVOList.add(productListVO);
        }
        productListFeedVO.setProductList(listVOList);
        productListFeedVO.setTotal(total);
        productListFeedVO.setPageSize(pageSize);
        return productListFeedVO;
    }

    @RequestMapping("/product/consoleInfo")
    public ProductInfoVO consoleInfo(@RequestParam("productId") Long productId) {
        Product product = productService.getById(productId);
        if (product == null) {
            return null;
        }
        ProductInfoVO productInfoVO = new ProductInfoVO();
        productInfoVO.setCoverImages(Arrays.stream(product.getCoverImages().split("\\$")).toList());
        productInfoVO.setName(product.getName());
        productInfoVO.setPrice(product.getPrice().floatValue());
        productInfoVO.setProductDesc(product.getProductDesc());
        productInfoVO.setSpecs(product.getSpecs());
        Long createTime = product.getCreateTime();
        Long updateTime = product.getUpdateTime();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

        String createTimeStr = sdf.format(new Date(createTime * 1000));
        String updateTimeStr = sdf.format(new Date(updateTime * 1000));

        productInfoVO.setCreateTime(createTimeStr);
        productInfoVO.setUpdateTime(updateTimeStr);

        return productInfoVO;
    }
}
