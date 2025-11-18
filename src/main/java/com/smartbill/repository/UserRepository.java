package com.smartbill.repository;
import com.smartbill.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    @Query("SELECT u FROM User u JOIN FETCH u.shop WHERE u.username = :username AND u.shop.id = :shopId")
    Optional<User> findByUsernameAndShopIdWithShop(@Param("username") String username, @Param("shopId") Long shopId);

    @Query("SELECT u FROM User u JOIN FETCH u.shop WHERE u.id = :id")
    Optional<User> findByIdWithShop(@Param("id") Long id);

    @Query("SELECT u FROM User u JOIN FETCH u.shop s WHERE s.id = :shopId")
    List<User> findAllByShopId(@Param("shopId") Long shopId);
}
