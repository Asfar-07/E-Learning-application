package com.example.E_learning.Service;

import com.example.E_learning.Model.EmailDataModel;
import com.example.E_learning.Model.UserDataModel;
import com.example.E_learning.Repository.UserRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.time.LocalDateTime;


@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;
    @Autowired
    private TemplateEngine templateEngine;
    @Autowired
    private UserRepository repository;
    public void sendContactMail(EmailDataModel emailDataModel,String toEmail) throws MessagingException {

        Context context = new Context();
        context.setVariable("fullName", emailDataModel.getName());
        context.setVariable("companyName", emailDataModel.getCompanyName());
        context.setVariable("email", emailDataModel.getEmail());
        context.setVariable("phone", emailDataModel.getPhoneNo());
        context.setVariable("country", emailDataModel.getCountry());
        context.setVariable("message", emailDataModel.getMessage());
        String htmlContent = templateEngine.process("contact-mail", context);

        // Send email
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setTo(toEmail);
        helper.setSubject("Welcome to E-Learning!");
        helper.setText(htmlContent, true); // true = HTML

        mailSender.send(message);
    }

    // Send OTP to email
    public void sendOtpToEmail(String email) throws MessagingException {
        UserDataModel userDataModel=repository.findByEmail(email).orElse(null);
        System.out.println(userDataModel);
        if (userDataModel == null) {
            System.out.println("No user found with this email");
            throw new IllegalArgumentException("No user found with this email");
        };

        String otp = OtpGenerator.generateOtp();
        userDataModel.setOtp(otp);
        userDataModel.setOtpGeneratedTime(LocalDateTime.now());
        repository.save(userDataModel);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setTo(email);
        helper.setSubject("Password Reset OTP");
        helper.setText(
                "<h3>Reset Password Request</h3>" +
                        "<p>Your OTP is:</p>" +
                        "<h2 style='color:blue;'>" + otp + "</h2>" +
                        "<p>This OTP is valid for 2 minutes.</p>",
                true
        );

        mailSender.send(message);
    }
    public boolean validateOtp(String email, String otp) {
        UserDataModel user = repository.findByEmail(email).orElse(null);
        if (user == null) return false;

        if (user.getOtp() == null) return false;
        if (!user.getOtp().equals(otp)) return false;

        LocalDateTime now = LocalDateTime.now();
        if (user.getOtpGeneratedTime().plusMinutes(2).isBefore(now)) {
            return false;
        }

        user.setOtp(null);
        user.setOtpGeneratedTime(null);
        repository.save(user);
        return true;
    }
}
