package com.example.sendmail.repository;

import com.example.sendmail.model.otpCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface otpRepository extends JpaRepository<otpCode,Long> {
    Optional<otpCode>findByEmail(String email);
}
