public class Bank {

    private String name;
    private Arraylist<Account>account;
    private String pin;

    public Bank(String bankName) {
        this.name = bankName;
        this.account = <accountNumber>;
    }

    public registerCustomer(String accountName, String accountNumber) {
        return Account;
       public newAccount(String accountName, String pin, String accountNumber) {
            newAccount.add(Account)
            System.out.println("Customer account created successfully");
            return newAccount;
        }
    }

    public void findAccount(String accountNumber) {
        return Account;

        if (accountNumber.equalaccountNumber) {
            return account;
        }
    }
    return null;
    }

    public void deposit(String accountNumber, double amount){
        Account account = findAccount(accountNumber);
        if(account is! null){
            get account.deposit(amount);
            System.out.println("Deposit successful");
        }else{
            System.out.println("Account not fount");
        }
    }
    public void withdraw(String accountNumber, double amount, String pin) {
        Account account = findAccount(accountNumber);

        if (account is !null){
            Account account.withdraaw(String amount, String pin);
            System.out.println("Withdrawal successful");
        }else{
            System.out.println("Account not found");
        }
    }
    public transfer(String senderNumber, String receiverNumber, double amount, String pin) {
        public void findAccount sender = findAccount(senderNumber);
        reciever = findAccount(recieverNumber);
        if (sender is !null && receiver is !null){
            send.withdraw( double amount, String pin);
            receiver.deposit(String)
        }
    public checkBalance(String accountNumber, String pin) {
            return double ;
            Account account = findAccount(accountNumber).
            if (account is !null){
                return account.checkBalance(pin);
                else{
                    System.out.println("Account not found");
//                    return 0;
                }

            }
    public removeAccount(String accountNumber, String pin) {
                Account account = findAccount(accountNumber);
                if (account is null){
                }
                if (account.equalspin) {
                    account remove.(account);
                    System.out.println("Account removed successfully");
                else{
                        throw new invaidPinException("InvalidPinException");
                    }
                else{
                        System.out.println("Account not found");
                    }
                }
            }


        }

        }

