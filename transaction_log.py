def deposit(amount, account_balance, transactions):
    account_balance += amount
    record = f"Deposited: ₦{amount} | New Balance: ₦{account_balance}"
    
    transactions = transactions.append(record)
    print(record)
    
    return account_balance, transactions

def withdraw(amount, account_balance, transactions):
    if amount <= account_balance:
        account_balance -= amount
        record = f"Withdrew: ₦{amount} | New Balance: ₦{account_balance}"
    else:
        record = "Withdrawal failed: insufficient funds"

    transactions.append(record)
    print(record)
    return account_balance

def show_transactions(transactions):
    if not transactions:
        print("No transactions yet.")
    else:
        print("Transactions so far:")
        count = 1
        for transaction in transactions:
            print(f"{count}. {transaction}")
            count += 1

def main():
    account_balance = 0
    transactions = []

    while True:
        print("\nWelcome to Transaction Log App")
        print("1. Deposit")
        print("2. Withdraw")
        print("3. Show Transactions")
        print("4. Exit")

        choice = input("Enter your choice: ")

        if choice == "1":
            amount = float(input("Enter deposit amount: "))
            account_balance = deposit(amount, account_balance, transactions)

        elif choice == "2":
            amount = float(input("Enter withdrawal amount: "))
            account_balance = withdraw(amount, account_balance, transactions)

        elif choice == "3":
            show_transactions(transactions)

        elif choice == "4":
            print(f"\nFinal Balance: ₦{account_balance}")
            show_transactions(transactions)
            print("Thank you for using Transaction Log App!")
            break

        else:
            print("Invalid choice. Please try again.")

        main()




