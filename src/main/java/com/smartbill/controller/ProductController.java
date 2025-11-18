package com.smartbill.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartbill.dto.ProductDTO;
import com.smartbill.service.ProductServiceImpl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductServiceImpl service;


    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    @PostMapping
    public ProductDTO create(@RequestBody @Valid ProductDTO dto) { return service.createProduct(dto); }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','CASHIER')")
    @GetMapping
    public List<ProductDTO> getAll() { return service.getProducts(); }
    
    @GetMapping
    public List<ProductDTO> deleteProduct() { return service.getProducts(); }
}
