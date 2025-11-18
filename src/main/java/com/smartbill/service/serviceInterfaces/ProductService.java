package com.smartbill.service.serviceInterfaces;

import java.util.List;

import com.smartbill.dto.ProductDTO;

public interface ProductService {
    ProductDTO createProduct(ProductDTO dto, Long shopId);
    List<ProductDTO> getProductsByShop(Long shopId);
    ProductDTO updateProduct(Long id, ProductDTO dto);
    void deleteProduct(Long id);
}

