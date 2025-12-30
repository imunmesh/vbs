package com.example.vbs.demo.dto;

public class TransactionDto {

    private double amount;
    private int id;

    public TransactionDto() {
    }

    public TransactionDto(double amount, int id) {
        this.amount = amount;
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
