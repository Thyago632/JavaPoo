
package org.example.service.impl;

import org.example.service.EmailService;

public class SmtpEmailService implements EmailService {
    @Override
    public void sendEmailConfirmation(String email) {
        System.out.println("Enviando e-mail via SMTP para: " + email);
    }
}
