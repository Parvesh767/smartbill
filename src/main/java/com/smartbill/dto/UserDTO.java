package com.smartbill.dto;

import lombok.Data;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String role;
    private Long shopId;
    private String shopName;
    private String password;
}