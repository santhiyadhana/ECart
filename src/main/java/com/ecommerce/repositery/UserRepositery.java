package com.ecommerce.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import com.ecommerce.entity.User;
public class UserRepository extends JpaRepository<User ,Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    @Query("SELECT u FROM User u WHERE u.username = :username OR u.email = :email");
    Optional<User> findUsernameOrEmail(@Param("username") String username, @Param("email")String email);
    Optional <User> findByUsernameOrEmail(String username, String email);
}