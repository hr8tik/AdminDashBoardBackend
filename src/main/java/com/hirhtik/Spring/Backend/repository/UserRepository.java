package com.hirhtik.Spring.Backend.repository;

import com.hirhtik.Spring.Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Integer> {
    User findByUsername(String Username);
    boolean existsByUsername(String username);

}
