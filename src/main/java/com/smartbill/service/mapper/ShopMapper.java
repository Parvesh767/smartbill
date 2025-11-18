package com.smartbill.service.mapper;

import org.mapstruct.Mapper;

import com.smartbill.dto.ShopDTO;
import com.smartbill.entity.Shop;

@Mapper(componentModel = "spring")
public interface ShopMapper {
    ShopDTO toDto(Shop shop);
    Shop toEntity(ShopDTO dto);
}