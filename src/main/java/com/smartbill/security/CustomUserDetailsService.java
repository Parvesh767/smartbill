package com.smartbill.security;

import com.smartbill.entity.User;
import com.smartbill.repository.UserRepository;
import com.smartbill.tenant.TenantContext;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // When authenticating, we expect username + X-SHOP-ID header set.
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Long shopId = TenantContext.getCurrentShop();
        if (shopId == null) {
            throw new UsernameNotFoundException("No shop id present in request (X-SHOP-ID)");
        }
        User user = userRepository.findByUsernameAndShopIdWithShop(username, shopId)
                .orElseThrow(() -> new UsernameNotFoundException("User not found in shop"));
        return new CustomUserDetails(user);
    }
}
