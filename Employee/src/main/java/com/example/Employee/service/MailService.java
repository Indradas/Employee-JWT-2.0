package com.example.Employee.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {
    @Autowired
    private JavaMailSender javaMailSender;

    public void sendSimpleEmail(String toMail,String subject,String body){
        SimpleMailMessage  message= new SimpleMailMessage();
        message.setTo(toMail);
        message.setSubject(subject);
        message.setText("what's up bro??");
        message.setFrom("indraneel.das@aot.edu.in");  // same as spring.mail.username
        javaMailSender.send(message);
        System.out.println("✅ Email sent successfully to: " + toMail);
    }
}
