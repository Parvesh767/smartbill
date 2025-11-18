package com.smartbill.service.mapper;

import org.mapstruct.Mapper;

import com.smartbill.dto.InvoiceDTO;
import com.smartbill.entity.Invoice;

@Mapper(componentModel = "spring", uses = {InvoiceItemMapper.class})
public interface InvoiceMapper {
    InvoiceDTO toDto(Invoice entity);
}
