package com.example.carsapi.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService
{

    private static final Logger log = LoggerFactory.getLogger(MailService.class);

    private final JavaMailSender mailSender;
    private final String from;
    private final String to;

    public MailService(JavaMailSender mailSender,
                       @Value("${spring.mail.username:}") String from,
                       @Value("${cars.mail.to:}") String to) {
        this.mailSender = mailSender;
        this.from = from;
        this.to = to;
    }

    public void send(String subject, String text) {
        if (from.isBlank() || to.isBlank()) {
            log.warn("Mail is not configured (MAIL_USERNAME / MAIL_PASSWORD), email was not sent");
            return;
        }
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(from);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);
        } catch (MailException e) {
            log.error("Failed to send email: {}", e.getMessage());
        }
    }
}

