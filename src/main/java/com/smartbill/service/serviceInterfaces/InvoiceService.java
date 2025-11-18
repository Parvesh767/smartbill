package com.smartbill.service.serviceInterfaces;

import java.util.List;

import com.smartbill.dto.InvoiceDTO;

public interface InvoiceService {
    InvoiceDTO createInvoice(InvoiceDTO dto);
    List<InvoiceDTO> getInvoicesByShop(Long shopId);
}

