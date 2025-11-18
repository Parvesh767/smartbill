package com.smartbill.service.serviceInterfaces;

import java.util.List;

import com.smartbill.dto.CustomerDTO;

public interface CustomerService {
    CustomerDTO createCustomer(CustomerDTO dto, Long shopId);
    List<CustomerDTO> getCustomers(Long shopId);
}
