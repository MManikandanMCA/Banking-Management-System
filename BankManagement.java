import java.util.*;
public class BankManagement {
    private static Map<Integer, BankAccount>Accounts = new HashMap<>();
    private static Scanner Sc= new Scanner(System.in);
    //get account number
    private static BankAccount getAccountNumber(){
        System.out.println("Enter your Account Number : ");
        int accountnum = Sc.nextInt();
        BankAccount acc= Accounts.get(accountnum);
        if(acc == null){
            System.out.println("Account number not fount");
        }
        return acc;
    }
    //create account 
    private static void createAccount(){
        System.out.println("Enter your name : ");
        String name= Sc.nextLine();
        System.out.println("Enter your initial Deposit");
        double deposit = Sc.nextDouble();
        BankAccount account = new BankAccount(name, deposit);
        Accounts.put(account.getAccountNumber(), account);
        System.out.println("Account created Successfully... Your Account number is: "+account.getAccountNumber());
    }

    //display account
    private static void displayAccount(){
        BankAccount ba = getAccountNumber();
        if(ba !=null){
            ba.display();
        }
    }

    //deposit 
    private static void deposit(){
        BankAccount acc= getAccountNumber();
        if (acc != null){
            System.out.println("Enter your deposit ammount : ");
            double dpamount = Sc.nextDouble();
            acc.deposit(dpamount);
            System.out.println("Amount deposit's..");
        }
    }
    //withdraw
    private static void withdraw(){
        BankAccount ba = getAccountNumber();
        if(ba != null){
            System.out.println("Enter your Withdraw Amount : ");
            double amount = Sc.nextDouble();
            if(ba.withdraw(amount)){
                System.out.println("Withdraw Successfully..");
            }else{
                System.out.println("Insufficient balance..");
            }
        }
    }
    //balance
    private  static void Checkbalance(){
        BankAccount ba = getAccountNumber();
        if(ba != null){
            System.out.println("Your balance is "+ba.getbalance());
        }
    }
    public static void main(String[] args) {
        boolean running = true;
        while(running){
            System.out.println("\n++++++++++++ Bank Management System +++++++++++ ");
            System.out.println("1. Create Account");
            System.out.println("2. View Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice= Sc.nextInt();
            Sc.nextLine();
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> displayAccount();
                case 3 -> deposit();
                case 4 -> withdraw();
                case 5 -> Checkbalance();
                case 6 -> running = false;
                default -> System.out.println("Invalid option.. Try again"); 
            }
        }
    }
}
