package com.smartbill.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartbill.dto.CustomerDTO;
import com.smartbill.dto.ProductDTO;
import com.smartbill.entity.Customer;
import com.smartbill.entity.Product;
import com.smartbill.entity.Shop;
import com.smartbill.repository.ProductRepository;
import com.smartbill.repository.ShopRepository;
import com.smartbill.service.mapper.ProductMapper;
import com.smartbill.service.serviceInterfaces.ProductService;
import com.smartbill.tenant.TenantContext;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl{

    private final ProductRepository repo;
    private final ShopService shop;
    private final ProductMapper mapper;

    
    
    public ProductDTO createProduct(ProductDTO dto) {
        Product entity = mapper.toEntity(dto);
        entity.setShop(TenantContext.getCurrentShop() != null ? shop.getShopEntityById(TenantContext.getCurrentShop()) : null);
        return mapper.toDto(repo.save(entity));
    }

    public List<ProductDTO> getProducts() {
        return repo.findByShopId(TenantContext.getCurrentShop()).stream()
                   .map(mapper::toDto).collect(Collectors.toList());
    }
    
//    @Override
//    public ProductDTO createProduct(ProductDTO dto, Long shopId) {
//        Shop shop = shopRepo.findById(shopId)
//                .orElseThrow(() -> new RuntimeException("Shop not found"));
//        Product product = mapper.toEntity(dto);
//        product.setShop(shop);
//        return mapper.toDto(productRepo.save(product));
//    }
//
//    @Override
//    public List<ProductDTO> getProductsByShop(Long shopId) {
//        return productRepo.findByShopId(shopId)
//                .stream()
//                .map(mapper::toDto)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public ProductDTO updateProduct(Long id, ProductDTO dto) {
//        Product product = productRepo.findById(id)
//                .orElseThrow(() -> new RuntimeException("Product not found"));
//        product.setName(dto.getName());
//        product.setPrice(dto.getPrice());
//        product.setStock(dto.getStock());
//        return mapper.toDto(productRepo.save(product));
//    }
//
    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}

