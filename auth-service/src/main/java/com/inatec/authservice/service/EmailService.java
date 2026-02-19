package com.inatec.authservice.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendOtpEmail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("votre.email@gmail.com");
        message.setTo(to);
        message.setSubject("Votre code de vérification INATEC");
        message.setText("Bonjour,\n\nVotre code de vérification est : " + otp + "\n\nCe code expirera dans 5 minutes.\n\nCordialement,\nL'équipe INATEC");
        mailSender.send(message);
    }
}
