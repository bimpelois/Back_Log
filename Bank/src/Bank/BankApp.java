package Bank;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args){
        Bank bank = new bank ("National Bank");
        int choice;

            System.out.println("1. Register Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Remove Account");
            System.out.println("7. Exit");

        Scanner input;
        String choice = input.nextLine();

            if(choice==1){
                System.out.println("Enter your name");
                String name = input.nextLine();

                System.out.println("Enter your pin");
                String pin = input.nextLine();

                System.out.println("Enter your accountNumber");
                String accountNumber = input.nextLine();
                bank.registerCustomer(String name, String pin, String accountNumber);
            }
            else if(choice==2){
                System.out.println("enter your accountNumber");
                String accountNumber = input.nextLine();

                System.out.println("enter your desire amount");
                double amount = input.nextDouble();
                bank.deposit(String accountNumber;double amount;);
            }
            else if(choice==3){
                System.out.println("enter your accountNumber");
                String accountNumber = input.nextLine();

                System.out.println("enter your desire amount");
                double amount = input.nextDouble();

                System.out.println("enter your desire pin");
                String pin = input.nextLine();
                bank.transfer(String senderNumber, String receiverNumber, double amount, String pin);

            }
            else if(choice==5){
                System.out.println("enter your accountNumber");
                String accountNumber = input.nextLine();

                System.out.println("enter your desire pin");
                String pin = input.nextLine();
                balance + bank.checkBalance(String senderNumber, String pin);
                System.out.println("Balance = " + balance);
            }
            else if(choice==6){
                System.out.println("enter your accountNumber");
                String accountNumber = input.nextLine();

                System.out.println("enter your desire pin");
                String pin = input.nextLine();
                bank.removeAccount(String accountNumber, String pin);
            }
            else if(choice==7){
                System.out.println("Exiting the program");
               else{
                    System.out.println("Invalid option");
                }
            }

    }
}
