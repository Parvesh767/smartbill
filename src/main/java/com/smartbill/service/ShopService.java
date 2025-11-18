package com.smartbill.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartbill.dto.ShopDTO;
import com.smartbill.entity.Shop;
import com.smartbill.repository.ShopRepository;
import com.smartbill.service.mapper.ShopMapper;

@Service
public class ShopService {

    private final ShopRepository repo;
    private final ShopMapper mapper; // inject MapStruct mapper

    public ShopService(ShopRepository repo, ShopMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    public ShopDTO createShop(Shop shop) {
        Shop saved = repo.save(shop);
        return mapper.toDto(saved); // use injected mapper
    }

    public List<ShopDTO> getAllShops() {
        return repo.findAll()
                   .stream()
                   .map(mapper::toDto) // use mapper bean
                   .collect(Collectors.toList());
    }

    public Shop getShopEntityById(Long id) {
        return repo.findById(id)
                   .orElseThrow(() -> new RuntimeException("Shop not found"));
    }
}

