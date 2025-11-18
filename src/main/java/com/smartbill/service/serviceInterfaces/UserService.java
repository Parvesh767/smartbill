package com.smartbill.service.serviceInterfaces;

import java.util.List;

import com.smartbill.dto.UserDTO;

public interface UserService {
    UserDTO createUser(UserDTO dto);
    List<UserDTO> getUsersForAdmin();
    public List<UserDTO> getAllUser();
}
