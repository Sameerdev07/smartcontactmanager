
package com.smart.smartcontactmanager.service;

import jakarta.mail.PasswordAuthentication;
import java.util.Properties;

import org.springframework.stereotype.Service;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    public boolean sendEmail(String subject, String message, String to) {

        boolean f = false;

        // Sender email
        String from = "sameerpasha679845@gmail.com";

        // Gmail SMTP server
        String host = "smtp.gmail.com";

        // Get system properties
        Properties properties = System.getProperties();

        // Gmail SMTP configuration
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", "465");
        properties.put("mail.smtp.ssl.enable", "true");
        properties.put("mail.smtp.auth", "true");

        // Create mail session
        Session session = Session.getInstance(properties, new Authenticator() {

            @Override
            protected PasswordAuthentication getPasswordAuthentication() {

                return new PasswordAuthentication(
                        "sameerpasha679845@gmail.com",
                        "hyyphpfanfdtxmiv");
            }
        });

        // Debug mode
        session.setDebug(true);

        try {

            // Create email message
            MimeMessage m = new MimeMessage(session);

            // From email
            m.setFrom(new InternetAddress(from));

            // adding recipient to message
            m.addRecipient(
                    Message.RecipientType.TO,
                    new InternetAddress(to));

            // adding subject to message
            m.setSubject(subject);

            // adding text to message
            m.setText(message);
            m.setContent(message, "text/html");

            // Send email
            Transport.send(m);

            System.out.println("Email sent successfully........");

            f = true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return f;
    }

}
