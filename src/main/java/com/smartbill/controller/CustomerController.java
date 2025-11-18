package com.smartbill.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartbill.dto.CustomerDTO;
import com.smartbill.service.CustomerServiceImpl;
import com.smartbill.service.serviceInterfaces.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerServiceImpl service;

    public CustomerController(CustomerServiceImpl service) { this.service = service; }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','CASHIER')")
    @PostMapping
    public CustomerDTO create(@RequestBody @Valid CustomerDTO dto) { return service.createCustomer(dto); }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','CASHIER')")
    @GetMapping
    public List<CustomerDTO> getAll() { return service.getAllCustomers(); }
}

