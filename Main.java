import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        int choice;

        do {

            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Display All Accounts");
            System.out.println("4. Search Account");
            System.out.println("5. Delete Account");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. Check Account Balance");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.next();
                choice = 0;
            }
            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int savingsNumber = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String savingsName = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double savingsBalance;

                    do {
                        System.out.print("Enter Initial Balance: ");
                        savingsBalance = sc.nextDouble();

                        if (savingsBalance < 0) {
                            System.out.println("Balance cannot be negative!");
                        }

                    } while (savingsBalance < 0);

                    SavingsAccount savings = new SavingsAccount(
                            savingsNumber, savingsName, savingsBalance);

                    bank.addAccount(savings);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    int currentNumber = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String currentName = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double currentBalance = sc.nextDouble();

                    CurrentAccount current = new CurrentAccount(
                            currentNumber, currentName, currentBalance);

                    bank.addAccount(current);
                    break;

                case 3:
                    bank.displayAccounts();
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    int searchNumber = sc.nextInt();

                    bank.searchAccount(searchNumber);
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    int deleteNumber = sc.nextInt();

                    bank.deleteAccount(deleteNumber);
                    break;

                case 6:
                    System.out.print("Enter Account Number: ");
                    int depositNumber = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    bank.depositMoney(depositNumber, depositAmount);
                    break;

                case 7:
                    System.out.print("Enter Account Number: ");
                    int withdrawNumber = sc.nextInt();

                    System.out.print("Enter Withdraw Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    bank.withdrawMoney(withdrawNumber, withdrawAmount);
                    break; 

                case 8:
                    System.out.print("Enter Account Number: ");
                    int balanceNumber = sc.nextInt();

                    bank.checkBalance(balanceNumber);
                    break;    
                    
                case 9:
                    System.out.println("Thank you for using Banking Management System!");
                    break;    

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}