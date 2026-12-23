package com.example.mall.module.service;

import com.example.mall.module.entity.Product;
import com.example.mall.module.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductMapper productMapper;

    public List<Product> getAll() {
        return productMapper.getAll();
    }

    public Product getById(Long id) {
        return productMapper.getById(id);
    }

    public Long create(String coverImages, String name, Float price, String productDesc, String specs) {
        BigDecimal bd = BigDecimal.valueOf(price);
        Product product = new Product();
        product.setCoverImages(coverImages);
        product.setName(name);
        product.setPrice(bd);
        product.setProductDesc(productDesc);
        product.setSpecs(specs);
        long now = System.currentTimeMillis() / 1000;
        product.setCreateTime(now);
        product.setUpdateTime(now);
        product.setIsDeleted(0);
        productMapper.create(product);
        return product.getId();
    }

    public int update(Long id, String coverImages, String name, Float price, String productDesc, String specs) {
        BigDecimal bd = BigDecimal.valueOf(price);
        Product product = new Product();
        product.setId(id);
        product.setCoverImages(coverImages);
        product.setName(name);
        product.setPrice(bd);
        product.setProductDesc(productDesc);
        product.setSpecs(specs);
        long now = System.currentTimeMillis() / 1000;
        product.setUpdateTime(now);
        return productMapper.update(product);
    }

    public int delete(Long id) {
        long now = System.currentTimeMillis() / 1000;
        return productMapper.delete(id, now);
    }
}
