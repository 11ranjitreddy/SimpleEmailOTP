package com.Mail.Project.ApiController;

import com.Mail.Project.ApiServices.GmailServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GmailController {

    @Autowired
    private GmailServices gmailServices;

    @GetMapping("/sendotp")
    public ResponseEntity<String> sendOtp(){
        try {
            gmailServices.sendOtptoAdmin();
            return ResponseEntity.ok("otp send to admin");
        }catch (Exception ex){
            return ResponseEntity.status(500).body(ex.getMessage());
        }
    }

}
