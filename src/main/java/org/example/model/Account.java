package org.example.model;

public class Account {
    private final String username;
    private final String email;

    public Account(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }
}
