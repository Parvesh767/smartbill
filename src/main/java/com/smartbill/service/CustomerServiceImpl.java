package com.smartbill.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartbill.dto.CustomerDTO;
import com.smartbill.entity.Customer;
import com.smartbill.repository.CustomerRepository;
import com.smartbill.service.mapper.CustomerMapper;
import com.smartbill.tenant.TenantContext;

@Service
public class CustomerServiceImpl {
    private final CustomerRepository repo;
    private final CustomerMapper mapper;
    private final ShopService shopService;
    

    public CustomerServiceImpl(CustomerRepository repo, CustomerMapper mapper,ShopService shopService) {
        this.repo = repo; 
        this.mapper = mapper;
        this.shopService=shopService;
    }

    public CustomerDTO createCustomer(CustomerDTO dto) {
        Customer entity = mapper.toEntity(dto);
        entity.setShop(TenantContext.getCurrentShop() != null ? shopService.getShopEntityById(TenantContext.getCurrentShop()) : null);
        return mapper.toDto(repo.save(entity));
    }

    public List<CustomerDTO> getAllCustomers() {
        return repo.findByShopId(TenantContext.getCurrentShop()).stream()
                   .map(mapper::toDto).collect(Collectors.toList());
    }
}


