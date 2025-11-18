package com.smartbill.repository;
import com.smartbill.entity.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ShopRepository extends JpaRepository<Shop, Long> {
	
	
}
