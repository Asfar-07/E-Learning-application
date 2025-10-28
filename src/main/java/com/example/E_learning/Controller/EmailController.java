package com.example.E_learning.Controller;

import com.example.E_learning.Model.EmailDataModel;
import com.example.E_learning.Service.EmailService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class EmailController {
    @Value("${company.email}")
    private String companyEmail;
    @Autowired
    EmailService emailService;
    @GetMapping("/contact")
    public  String Contact(Model model){
        model.addAttribute("mailData",new EmailDataModel());
        return "contact-page";
    }
    @PostMapping("/sendcontactmail")
    public String contactMail(EmailDataModel emailDataModel) throws MessagingException {
        emailService.sendContactMail(emailDataModel,companyEmail);
        return "redirect:/contact";
    }
    @GetMapping("/resetpass")
    public String ResetPass(){

        return "reset-page";
    }
    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestParam String email) throws MessagingException {
        try {
            System.out.println(email);
            emailService.sendOtpToEmail(email);
            return ResponseEntity.ok("OTP sent to " + email);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ResponseEntity.badRequest().body("Invalid email or user not found");
        }
    }
    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestParam String email, @RequestParam String otp) {
        boolean valid = emailService.validateOtp(email, otp);
        if (valid) {
            return ResponseEntity.ok("VALID");
        } else {
            return ResponseEntity.badRequest().body("Invalid or expired OTP");
        }
    }

}
