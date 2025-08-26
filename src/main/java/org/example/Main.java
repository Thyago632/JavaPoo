package org.example;

import org.example.service.AccountService;
import org.example.service.EmailService;
import org.example.service.LoggerService;
import org.example.service.impl.ConsoleLoggerService;
import org.example.service.impl.SmtpEmailService;

public class Main {
    public static void main(String[] args) {
        EmailService emailService = new SmtpEmailService();
        LoggerService loggerService = new ConsoleLoggerService();

        AccountService accountService = new AccountService(emailService, loggerService);
        accountService.createAccount("joao", "joao@email.com");
    }
}
