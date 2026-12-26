import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BankAccount {
    //Account Information
    String accountNumber;
    String accountHolder;
    double balance;

    //Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    //Deposit Money
    public void deposit(double amount){
        if(amount > 0){
            balance +=amount;
            System.out.println("Deposit Successful: " + amount);
        }else{
            System.out.println("Invalid deposit amount!");
        }
    }

    //Withdraw Money
    public void withdraw(double amount) throws InsufficientAmountException{
        if(amount <= 0){
            System.out.println("Invalid withdraw amount!");
        } else if (amount > balance) {
            throw new InsufficientAmountException(
                    "Insufficient balance! Your Current Balance is: " + balance
            );
        }else{
            balance -=amount;
            System.out.println("Withdrawal Successful: " + amount);
        }
    }

    //Check Amount Balance
    public void checkBalance(){
        System.out.println("Current Balance: " + balance);
    }

    //Load Account Information Form File
    public void loadAccountFromFile(String filename) throws IOException{
        try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }
    }

    //Calculate Interest
    public static void calculateInterest(String input) throws NumberFormatException{
        double amount = Double.parseDouble(input);
        double interestRate = 0.05;
        double interest = amount * interestRate;
        System.out.println("Interest Amount: " + interest);
    }
}
