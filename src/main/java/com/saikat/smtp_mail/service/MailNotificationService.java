package com.saikat.smtp_mail.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailNotificationService {
    private final JavaMailSender mailSender;
    private final String to;
//    private final String password;

    public MailNotificationService(
            JavaMailSender mailSender,
            @Value("${app.notification.mail.to}") String to) {
        this.mailSender = mailSender;
        this.to = to;
    }

    public void sendSimpleEmail() {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("smtp-mail application started");
        message.setText("The application is running.");
        mailSender.send(message);
    }
}
