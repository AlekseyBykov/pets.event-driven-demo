package dev.abykov.pets.common.rabbitmq.dto;

public class AccountMessage {

    private String username;

    public AccountMessage() {
    }

    public AccountMessage(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
