package com.smartbill.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShopDTO {
	
	    private Long id;
	    private String name;
	    private String address;
	    private String contactNumber;
	    private String code;
	    private LocalDateTime createdAt;
	

    
}
