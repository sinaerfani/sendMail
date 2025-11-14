package com.example.sendmail.controller;

import com.example.sendmail.service.EmailService;
import com.example.sendmail.service.otpService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class LoginController {
    private final EmailService emailService;
    private final otpService otpService;

    public LoginController(EmailService emailSender, com.example.sendmail.service.otpService otpService) {
        this.emailService = emailSender;
        this.otpService = otpService;
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String email,@RequestParam String subject){
       emailService.sendEmail(email,subject);
       return ResponseEntity.ok().build();
    }
    @PostMapping("/verify")
    public ResponseEntity<?> verify(@RequestParam String email,@RequestParam String otp){
        boolean isValid=otpService.validateOtp(otp,email);
        if (isValid) {
            return ResponseEntity.ok("OTP is valid. Login successful.");
        }

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body("Invalid or expired OTP");
    }

}
