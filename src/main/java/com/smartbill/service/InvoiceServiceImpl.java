package com.smartbill.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.smartbill.dto.InvoiceDTO;
import com.smartbill.dto.InvoiceItemDTO;
import com.smartbill.entity.Customer;
import com.smartbill.entity.Invoice;
import com.smartbill.entity.InvoiceItem;
import com.smartbill.entity.Product;
import com.smartbill.entity.Shop;
import com.smartbill.entity.User;
import com.smartbill.repository.CustomerRepository;
import com.smartbill.repository.InvoiceRepository;
import com.smartbill.repository.ProductRepository;
import com.smartbill.repository.ShopRepository;
import com.smartbill.repository.UserRepository;
import com.smartbill.service.mapper.InvoiceMapper;
import com.smartbill.service.serviceInterfaces.InvoiceService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;
    private final ShopRepository shopRepo;
    private final UserRepository userRepo;
    private final InvoiceMapper mapper;

    @Override
    public InvoiceDTO createInvoice(InvoiceDTO dto) {
        Customer customer = customerRepo.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Shop shop = shopRepo.findById(dto.getShopId())
                .orElseThrow(() -> new RuntimeException("Shop not found"));
        User user = userRepo.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Invoice invoice = new Invoice();
        invoice.setCustomer(customer);
        invoice.setShop(shop);
        invoice.setUser(user);
        invoice.setCreatedAt(LocalDateTime.now());
        invoice.setTotalAmount(dto.getTotalAmount());

        for (InvoiceItemDTO itemDto : dto.getItems()) {
            Product product = productRepo.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            InvoiceItem item = new InvoiceItem();
            item.setProduct(product);
            item.setQuantity(itemDto.getQuantity());
            item.setSubtotal(itemDto.getSubtotal());
            item.setInvoice(invoice);
            invoice.getItems().add(item);

            // Update stock
            product.setStock(product.getStock() - itemDto.getQuantity());
        }

        Invoice saved = invoiceRepo.save(invoice);
        return mapper.toDto(saved);
    }

    @Override
    public List<InvoiceDTO> getInvoicesByShop(Long shopId) {
        return invoiceRepo.findByShopId(shopId)
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}

