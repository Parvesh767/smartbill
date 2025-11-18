package com.smartbill.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceDTO {
    private Long id;
    private Long customerId;
    private Long userId;
    private Long shopId;
    private Double totalAmount;
    private LocalDateTime createdAt;
    private List<InvoiceItemDTO> items;
}
