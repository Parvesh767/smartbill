package com.smartbill.service.mapper;

import org.mapstruct.Mapper;

import com.smartbill.dto.InvoiceItemDTO;
import com.smartbill.entity.InvoiceItem;

@Mapper(componentModel = "spring")
public interface InvoiceItemMapper {
    InvoiceItemDTO toDto(InvoiceItem entity);
    InvoiceItem toEntity(InvoiceItemDTO dto);
}

