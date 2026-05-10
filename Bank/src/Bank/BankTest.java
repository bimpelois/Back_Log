package Bank;

public class BankTest {
    public static void main(String[]args){
        Bank bank = new bank ("My Bank");
        bank.registerCustomer("john","1234",1001);
        bank.registerCustomer("Mary", "5678", 1002);
        bank.deposit(1001,5000);
        bank.withdraw(1001,1000,"1234");
        bank.transfer(1001,1002,2000,"1234");
        balance = bank.checkBalance(1001,"1234");
        System.out.println("Remaining Balance: " )+ balance;

    }
}
