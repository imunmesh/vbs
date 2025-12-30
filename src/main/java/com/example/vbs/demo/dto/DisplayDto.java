package com.example.vbs.demo.dto;


public class DisplayDto {

    private String username;
    private double balance;

    public DisplayDto() {
    }

    public DisplayDto(String username, double balance) {
        this.username = username;
        this.balance = balance;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
