package Bank;

public interface BankService {

    void deposit(String accNo,int amount);
    void withdraw(int amount, String accNo, String pin);
    int getBalance(String accNo, String pin);

}
