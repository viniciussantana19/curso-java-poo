package model.entities;

public class Account {

    private Integer accountNumber;
    private String name;
    private Double balance;

    public Account(Integer accountNumber, String name) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = 0.0;
    }

    public Account(Integer accountNumber, String name, Double value) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = value;
    }

    public Integer getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getBalance() {
        return balance;
    }

    public void deposit(Double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balance += amount;
    }

    public void withdraw(Double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balance -= amount + 5.0;
    }

    @Override
    public String toString() {
        return "accountNumber=" + getAccountNumber() +
                ", Holder= " + getName() + ", Balance: " + getBalance()
                ;
    }
}
