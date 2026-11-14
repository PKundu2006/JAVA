package ku.cse.oop;

import java.util.Random;

public class Transaction {

    private double amount;
    private String accountNumber;
    private String operation;
    private double balance;
    private int transactionId;


    public Transaction(String accountNumber,String operation, double amount, double balance) {

        this.amount = amount;
        this.accountNumber = accountNumber;
        this.operation = operation;
        this.balance = balance;

        Random rand = new Random();
        this.transactionId = rand.nextInt(10000, 99999);
    }


    public String getAccountNumber()
    {
        return this.accountNumber;
    }

    public String transactionDetails(){
        return operation + ": " + amount + " "  + "\nBalance: " + balance + "\nTransaction Id: " + transactionId;
    }
    public String toString() {
        return operation + ": " + amount + " " + "\nAccount Number: " + accountNumber + " ";
    }
}
