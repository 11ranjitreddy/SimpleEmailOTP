package com.Mail.Project.ApiServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Random;

@Service
public class GmailServices {
    @Autowired
    private JavaMailSender gmailSender;

    private final String ADMIN_GMAIL_ID="ranjithredd8479@gmail.com";

    private String last_OTP;

    private Instant otpTimeStamp;

    public void sendOtptoAdmin(){
       // String otp= String.valueOf(1000000 + newRandom().nextInt(9000000));
        String otp= String.format("%05d",new Random().nextInt(1000000));
        this.last_OTP=otp;
        this.otpTimeStamp=Instant.now();

        SimpleMailMessage message=new SimpleMailMessage();
        message.setFrom("ranjithredd8479@gmail.com");
        message.setTo(ADMIN_GMAIL_ID);
        message.setText("Your OTP for verification :" +otp);
        message.setSubject("OTP Verification");

      gmailSender.send(message);
    }
}
