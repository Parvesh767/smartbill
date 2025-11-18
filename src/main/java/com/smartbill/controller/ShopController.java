package com.smartbill.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartbill.dto.ShopDTO;
import com.smartbill.entity.Shop;
import com.smartbill.service.ShopService;

@RestController
@RequestMapping("/api/shops")
public class ShopController {
    private final ShopService service;
    public ShopController(ShopService service){this.service=service;}

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ShopDTO create(@RequestBody Shop shop){ return service.createShop(shop); }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<ShopDTO> all(){ return service.getAllShops(); }
}
