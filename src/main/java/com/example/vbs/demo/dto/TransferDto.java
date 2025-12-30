package com.example.vbs.demo.dto;


public class TransferDto {

    private String username;
    private int id;
    private double amount;

    public TransferDto() {
    }

    public TransferDto(String username, int id, double amount) {
        this.username = username;
        this.id = id;
        this.amount = amount;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
