import java.util.ArrayList;

public class Bank {

    private ArrayList<BankAccount> accounts = new ArrayList<>();

        public void addAccount(BankAccount account) {

        for (BankAccount existingAccount : accounts) {

            if (existingAccount.getAccountNumber() == account.getAccountNumber()) {
                System.out.println("Account number already exists!");
                return;
            }
        }

        accounts.add(account);
        System.out.println("Account created successfully!");
    }

    public void displayAccounts() {

        if (accounts.isEmpty()) {
            System.out.println("No accounts available!");
            return;
        }

        for (BankAccount account : accounts) {

            System.out.println("Account Number: " + account.getAccountNumber());
            System.out.println("Account Holder: " + account.getAccountHolderName());
            System.out.println("Balance: " + account.getBalance());
            account.displayAccountType();
            System.out.println("-------------------------");
        }
    }
        public void searchAccount(int accountNumber) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                System.out.println("Account Found!");
                System.out.println("Account Number: " + account.getAccountNumber());
                System.out.println("Account Holder: " + account.getAccountHolderName());
                System.out.println("Balance: " + account.getBalance());
                account.displayAccountType();

                return;
            }
        }

        System.out.println("Account not found!");
    }
        public void deleteAccount(int accountNumber) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                accounts.remove(account);
                System.out.println("Account deleted successfully!");
                return;
            }
        }

        System.out.println("Account not found!");
    }
        public void depositMoney(int accountNumber, double amount) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                account.deposit(amount);
                return;
            }
        }

        System.out.println("Account not found!");
    }
    public void withdrawMoney(int accountNumber, double amount) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                account.withdraw(amount);
                return;
            }
        }

        System.out.println("Account not found!");
    }
        public void checkBalance(int accountNumber) {

        for (BankAccount account : accounts) {

            if (account.getAccountNumber() == accountNumber) {

                System.out.println("Account Holder: " + account.getAccountHolderName());
                System.out.println("Current Balance: " + account.getBalance());

                return;
            }
        }

        System.out.println("Account not found!");
    }
}