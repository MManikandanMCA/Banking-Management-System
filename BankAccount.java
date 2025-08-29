class BankAccount{
    private static int initialAccountNumber=100020;
    private int accountNumber;
    private double balance;
    private String name;
    //constructor
    public BankAccount(String name, double deposit){
        this.accountNumber=initialAccountNumber++;
        this.name=name;
        this.balance=deposit;
    }
    //Encapsulation
    public int getAccountNumber(){
        return accountNumber;
    }
    //deposit
    public void deposit(double amount){
        if(amount >0) this.balance+=amount;
    }
    //withdraw
    public boolean withdraw(double amount){
        if(amount>0 && balance >=amount){
            balance = balance-amount;
            return true;
        }
        return false;
    }
    public double getbalance(){
        return balance;
    }
    //display method
    public void display(){
        System.out.println("-----------------------------------");
        System.out.println("Account Number : "+accountNumber);
        System.out.println("Accounter Name : "+name);
        System.out.println("Balance Amount : "+balance);
        System.out.println("-----------------------------------");
    }
}