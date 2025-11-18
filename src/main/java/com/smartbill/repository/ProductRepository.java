package com.smartbill.repository;
import com.smartbill.entity.Product;
import com.smartbill.entity.Shop;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAllByShopId(Long shopId);

	Optional<Product> findByShopId(Long shopId);
}
