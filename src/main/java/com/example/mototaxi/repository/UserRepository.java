package com.example.mototaxi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.mototaxi.model.UserAccount;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUsername(String username);
}
