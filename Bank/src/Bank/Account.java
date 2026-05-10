package Bank;

import Bank.Exception.InsufficientFundsException;
import Bank.Exception.InvalidAmountException;

import java.math.BigDecimal;

public class Account{

    private String name;
    private int balance;
    private String pin;
    private String accNo;


    public Account(String name,int balance, String pin, String accNo){

        this.name = name;
        this.balance = 0;
        this.pin = pin;
        this.accNo = accNo;

    }


    public void deposit(int amount) {

        if(amount < 0){
            throw new InvalidAmountException("Invalid Amount");
        }
        balance + = amount;

    }


    public void withdraw(int amount, String pin){

        if(amount < 0){
            throw new InvalidAmountException("Amount is invalid");
        }
        if(amount < balance){
            throw new InsufficientFundsException("Insufficient Amount");
        }
        balance - = amount;

    }


    public int getBalance(String pin) {

        return balance;

    }


}