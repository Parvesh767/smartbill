package com.smartbill.service.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.smartbill.dto.ProductDTO;
import com.smartbill.entity.Product;

@Mapper(componentModel = "spring", uses = {ShopMapper.class})
public interface ProductMapper {

    ProductDTO toDto(Product product);

    Product toEntity(ProductDTO dto);

    List<ProductDTO> toDtoList(List<Product> products);

    List<Product> toEntityList(List<ProductDTO> dtos);
}