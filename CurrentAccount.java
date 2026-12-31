public class CurrentAccount extends BankAccount {

    public CurrentAccount(int accountNumber, String accountHolderName, double balance) {

        super(accountNumber, accountHolderName, balance);
    }

    @Override
    public void displayAccountType() {
        System.out.println("Account Type: Current Account");
    }
}