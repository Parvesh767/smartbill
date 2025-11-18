package com.smartbill.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartbill.entity.Invoice;
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findAllByShopId(Long shopId);
    Optional<Invoice> findByIdAndShopId(Long id, Long shopId);
	Optional<Invoice> findByShopId(Long shopId);
}
