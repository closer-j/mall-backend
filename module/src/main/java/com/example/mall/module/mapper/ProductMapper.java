package com.example.mall.module.mapper;

import com.example.mall.module.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ProductMapper {
    @Select("select * from product WHERE is_deleted = 0")
    List<Product> getAll();

    @Select("select * from product where id = #{id} AND is_deleted = 0")
    Product getById(@Param("id") long id);

    int create(@Param("product") Product product);

    int update(@Param("product") Product product);

    int delete(@Param("id") long id, @Param("deleteTime") long deleteTime);
}
