class BankAccount {
     String accountHolderName;
     String accountNumber;
     double balance;
     double dailyWithdrawalLimit;

    BankAccount(String accountHolderName, String accountNumber, double dailyWithdrawalLimit)
    {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
    }

    void deposit(double amount) {
        if (amount > 0) 
        balance = balance+amount;
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance= balance-amount;
        }
    }

     void checkBalance() {
        System.out.println("Balance:"+balance);
    }

     void displayAccountInfo() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        checkBalance();
    }
}

class BankingSystem {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("John Doe", "1234567890", 5000.0);

        account.displayAccountInfo();
        account.deposit(1000.0);
        account.withdraw(200.0);
        account.withdraw(6000.0); // Exceeds daily limit
        account.checkBalance();
        account.displayAccountInfo();
    }
}
