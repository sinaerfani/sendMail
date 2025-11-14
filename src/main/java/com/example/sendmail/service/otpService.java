package com.example.sendmail.service;

import com.example.sendmail.model.otpCode;
import com.example.sendmail.repository.otpRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class otpService {
    private final otpRepository otpRepository;

    public otpService(com.example.sendmail.repository.otpRepository otpRepository) {
        this.otpRepository = otpRepository;
    }
    public String generateOtp(String email){
        Random random=new Random();
      String otp=String.valueOf(random.nextInt(1000,9999));
      //حذف otps قبل
      otpRepository.findByEmail(email).ifPresent(otpRepository::delete);
      otpCode otpModel=new otpCode();
      otpModel.setEmail(email);
      otpModel.setCode(otp);
      otpModel.setCreatedAt(LocalDateTime.now());
      otpRepository.save(otpModel);
      return otp;
    }
    public boolean validateOtp(String otp,String email){
        otpCode savedOtp=otpRepository.findByEmail(email).
                orElseThrow(()->new RuntimeException("not.find.code"));
        Duration duration=Duration.between(savedOtp.getCreatedAt(),LocalDateTime.now());
        if (duration.toMinutes()>4){
            otpRepository.delete(savedOtp);
            return false;

        }
        if(savedOtp.getCode().equals(otp)){
            otpRepository.delete(savedOtp);
            return true;
        }
        return false;


    }
}









