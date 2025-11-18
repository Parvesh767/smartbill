package com.smartbill.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartbill.dto.InvoiceDTO;
import com.smartbill.service.serviceInterfaces.InvoiceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService service;

    @PreAuthorize("hasAnyRole('ADMIN','CASHIER')")
    @PostMapping
    public ResponseEntity<InvoiceDTO> createInvoice(@RequestBody InvoiceDTO dto) {
        return ResponseEntity.ok(service.createInvoice(dto));
    }

    @PreAuthorize("hasAnyRole('ADMIN','CASHIER')")
    @GetMapping("/shop/{shopId}")
    public ResponseEntity<List<InvoiceDTO>> getInvoices(@PathVariable Long shopId) {
        return ResponseEntity.ok(service.getInvoicesByShop(shopId));
    }
}
