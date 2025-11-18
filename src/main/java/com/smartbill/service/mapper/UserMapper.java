package com.smartbill.service.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.smartbill.dto.UserDTO;
import com.smartbill.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "shop.id", target = "shopId")
    @Mapping(source = "shop.name", target = "shopName")
    UserDTO toDto(User user);

    @Mapping(target = "shop", ignore = true)
    User toEntity(UserDTO dto);
}