package br.com.senior.mydomain.myservice.mail;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Properties;

@Service
public class EmailService {

    private final String host = "smtp.gmail.com";
    private final String user = "your_email@gmail.com";
    private final String password = "your_password";

    public void sendEmail(String to, String subject, String template, Map<String, String> variables) throws MessagingException {

        String body = template;
        if (variables != null) {
            for (Map.Entry<String, String> entry : variables.entrySet()) {
                body = body.replace("{" + entry.getKey() + "}", entry.getValue());
            }
        }

        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, password);
            }
        });

        MimeMessage message = new MimeMessage(session);
        message.setFrom(new InternetAddress(user));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
        message.setSubject(subject);
        message.setContent(body, "text/html; charset=UTF-8");

        Transport.send(message);
        System.out.println("Email sent successfully!");
    }
}
