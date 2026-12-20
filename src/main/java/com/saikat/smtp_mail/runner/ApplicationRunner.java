package com.saikat.smtp_mail.runner;

import com.saikat.smtp_mail.service.MailNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ApplicationRunner implements CommandLineRunner {

    private final MailNotificationService mailNotificationService;

    @Override
    public void run(String... args) throws Exception {
        log.info("Application started");
        try {
            log.info("Sending email.....");
            mailNotificationService.sendSimpleEmail();
            log.info("E-mail send successfully.");
        } catch (Exception e) {
            log.error("Error", e);
        }
    }
}
