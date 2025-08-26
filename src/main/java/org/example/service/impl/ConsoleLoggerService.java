package org.example.service.impl;

import org.example.service.LoggerService;

public class ConsoleLoggerService implements LoggerService {

    @Override
    public void logAccountCreation(String username) {
        System.out.println("[CONSOLE LOG] Conta criada para: " + username);
    }
}
