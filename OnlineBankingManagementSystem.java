
import java.util.*;

class BankAccount {

    private String accountHolder;
    private int accountNumber;
    private double balance;

    private ArrayList<String> transactionHistory = new ArrayList<>();

    public BankAccount(String accountHolder, int accountNumber, double balance) {

        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;

        transactionHistory.add("Account Created with Balance: ₹" + balance);

    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        if(amount > 0){

            balance += amount;

            transactionHistory.add("Deposited: ₹" + amount);

            System.out.println("₹" + amount + " deposited successfully");

        }

        else{

            System.out.println("Invalid Deposit Amount");

        }

    }

    public void withdraw(double amount) {

        if(amount > balance){

            System.out.println("Insufficient Balance");

        }

        else if(amount <= 0){

            System.out.println("Invalid Withdrawal Amount");

        }

        else{

            balance -= amount;

            transactionHistory.add("Withdrawn: ₹" + amount);

            System.out.println("₹" + amount + " withdrawn successfully");

        }

    }

    public void transfer(BankAccount receiver, double amount){

        if(amount > balance){

            System.out.println("Transfer Failed - Insufficient Balance");

        }

        else{

            balance -= amount;

            receiver.balance += amount;

            transactionHistory.add(
                    "Transferred ₹" + amount +
                    " to Account: " + receiver.accountNumber
            );

            receiver.transactionHistory.add(
                    "Received ₹" + amount +
                    " from Account: " + this.accountNumber
            );

            System.out.println("Transfer Successful");

        }

    }

    public void showTransactionHistory(){

        System.out.println("\nTransaction History for " + accountHolder);

        for(String history : transactionHistory){

            System.out.println(history);

        }

    }

    public void displayAccountDetails(){

        System.out.println("\n--------------------------------");

        System.out.println("Account Holder : " + accountHolder);

        System.out.println("Account Number : " + accountNumber);

        System.out.println("Current Balance: ₹" + balance);

        System.out.println("--------------------------------");

    }

}

public class OnlineBankingManagementSystem {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<BankAccount> accounts = new ArrayList<>();

    public static void main(String[] args) {

        boolean running = true;

        while(running){

            System.out.println("\n====================================");

            System.out.println(" ONLINE BANKING MANAGEMENT SYSTEM ");

            System.out.println("====================================");

            System.out.println("1. Create Account");

            System.out.println("2. View All Accounts");

            System.out.println("3. Deposit Money");

            System.out.println("4. Withdraw Money");

            System.out.println("5. Transfer Money");

            System.out.println("6. Transaction History");

            System.out.println("7. Exit");

            System.out.print("\nEnter Choice: ");

            int choice = scanner.nextInt();

            switch(choice){

                case 1:
                    createAccount();
                    break;

                case 2:
                    viewAccounts();
                    break;

                case 3:
                    depositMoney();
                    break;

                case 4:
                    withdrawMoney();
                    break;

                case 5:
                    transferMoney();
                    break;

                case 6:
                    transactionHistory();
                    break;

                case 7:
                    running = false;
                    System.out.println("Thank You for Using the System");
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        }

    }

    public static void createAccount(){

        scanner.nextLine();

        System.out.print("\nEnter Account Holder Name: ");

        String name = scanner.nextLine();

        System.out.print("Enter Account Number: ");

        int accountNumber = scanner.nextInt();

        System.out.print("Enter Initial Deposit: ");

        double balance = scanner.nextDouble();

        BankAccount account = new BankAccount(name, accountNumber, balance);

        accounts.add(account);

        System.out.println("Account Created Successfully");

    }

    public static void viewAccounts(){

        if(accounts.isEmpty()){

            System.out.println("\nNo Accounts Found");

            return;

        }

        for(BankAccount account : accounts){

            account.displayAccountDetails();

        }

    }

    public static BankAccount findAccount(int accountNumber){

        for(BankAccount account : accounts){

            if(account.getAccountNumber() == accountNumber){

                return account;

            }

        }

        return null;

    }

    public static void depositMoney(){

        System.out.print("\nEnter Account Number: ");

        int accountNumber = scanner.nextInt();

        BankAccount account = findAccount(accountNumber);

        if(account == null){

            System.out.println("Account Not Found");

            return;

        }

        System.out.print("Enter Deposit Amount: ");

        double amount = scanner.nextDouble();

        account.deposit(amount);

    }

    public static void withdrawMoney(){

        System.out.print("\nEnter Account Number: ");

        int accountNumber = scanner.nextInt();

        BankAccount account = findAccount(accountNumber);

        if(account == null){

            System.out.println("Account Not Found");

            return;

        }

        System.out.print("Enter Withdrawal Amount: ");

        double amount = scanner.nextDouble();

        account.withdraw(amount);

    }

    public static void transferMoney(){

        System.out.print("\nEnter Sender Account Number: ");

        int senderNumber = scanner.nextInt();

        BankAccount sender = findAccount(senderNumber);

        if(sender == null){

            System.out.println("Sender Account Not Found");

            return;

        }

        System.out.print("Enter Receiver Account Number: ");

        int receiverNumber = scanner.nextInt();

        BankAccount receiver = findAccount(receiverNumber);

        if(receiver == null){

            System.out.println("Receiver Account Not Found");

            return;

        }

        System.out.print("Enter Transfer Amount: ");

        double amount = scanner.nextDouble();

        sender.transfer(receiver, amount);

    }

    public static void transactionHistory(){

        System.out.print("\nEnter Account Number: ");

        int accountNumber = scanner.nextInt();

        BankAccount account = findAccount(accountNumber);

        if(account == null){

            System.out.println("Account Not Found");

            return;

        }

        account.showTransactionHistory();

    }

}
