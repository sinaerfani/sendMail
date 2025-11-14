package com.example.sendmail.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private final otpService otpService;


    public EmailService(JavaMailSender mailSender, com.example.sendmail.service.otpService otpService) {
        this.mailSender = mailSender;
        this.otpService = otpService;
    }
    public void sendEmail(String to,String subject){
        MimeMessage mimeMessage=mailSender.createMimeMessage();
        MimeMessageHelper helper=new MimeMessageHelper(mimeMessage);




        try {
        String otp=otpService.generateOtp(to);
            String emailText= Files.readString(Path.of("C:/Users/5590 2 IN 1/Desktop/spb PRACTICE/sendMail/src/main/resources/templates/email.html"));
           emailText=emailText.replace("isCode",otp);
            helper.setTo(to);
            helper.setText(emailText,true);
            helper.setSubject(subject);
            helper.setFrom("sinaerfani66@gmail.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
mailSender.send(mimeMessage);
    }
}
