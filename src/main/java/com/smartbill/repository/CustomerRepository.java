package com.smartbill.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartbill.entity.Customer;
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findAllByShopId(Long shopId);

	Optional<Customer> findByShopId(Long shopId);
}
