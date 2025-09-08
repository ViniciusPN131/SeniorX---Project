package br.com.senior.mydomain.myservice.mail;

import jakarta.mail.MessagingException;

public class EmailSendExample {

    public void emailSendExample() {
        String html = EmailTemplates.documentValidated("Vinícius", "CPF", "08/09/2025");

        EmailService emailService = new EmailService();
        try {
            emailService.sendEmail("recipient@domain.com", "Document Validated", html, null);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }

}
