package com.smartbill.service.mapper;

import org.springframework.stereotype.Component;

import com.smartbill.dto.CustomerDTO;
import com.smartbill.entity.Customer;
import com.smartbill.entity.Shop;

@Component
public class CustomerMapper {

    public CustomerDTO toDto(Customer entity) {
        if (entity == null) {
            return null;
        }

        CustomerDTO dto = new CustomerDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setPhone(entity.getPhone());
        dto.setEmail(entity.getEmail());
        dto.setAddress(entity.getAddress());

        // Map the shop ID safely
//        if (entity.getShop() != null) {
//            dto.;
//        }

        return dto;
    }

    public Customer toEntity(CustomerDTO dto) {
        if (dto == null) {
            return null;
        }

        Customer entity = new Customer();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setPhone(dto.getPhone());
        entity.setEmail(dto.getEmail());
        entity.setAddress(dto.getAddress());

        // Ignore shop mapping here; it will be set in the service
        // entity.setShop(shop); // handled in service

        return entity;
    }
}
