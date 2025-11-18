package com.smartbill.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.smartbill.dto.UserDTO;
import com.smartbill.entity.User;
import com.smartbill.repository.ShopRepository;
import com.smartbill.repository.UserRepository;
import com.smartbill.service.mapper.UserMapper;
import com.smartbill.service.serviceInterfaces.UserService;
import com.smartbill.tenant.TenantContext;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepo;
    private final ShopRepository shopRepo;
    private final PasswordEncoder encoder;
    private final UserMapper mapper;
    private final ShopService shopService;
    

	@Override
	public UserDTO createUser(UserDTO dto) {
		if(dto.getPassword() != null) {
			dto.setPassword(encoder.encode(dto.getPassword()));
		}
		
		 User entity = mapper.toEntity(dto);
	        entity.setShop(TenantContext.getCurrentShop() != null ? shopService.getShopEntityById(TenantContext.getCurrentShop()) : null);
	        return mapper.toDto(userRepo.save(entity));
	}

	@Override
	public List<UserDTO> getUsersForAdmin() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDTO> getAllUser() {
		 return userRepo.findAllByShopId(TenantContext.getCurrentShop()).stream()
                 .map(mapper::toDto).toList();
	}
}
