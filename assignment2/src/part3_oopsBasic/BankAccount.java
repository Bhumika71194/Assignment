package part3_oopsBasic;


public class BankAccount {
    private String accountNumber;
    private String holderName;
    private double balance;
    private String accountType;
    private int transactionCount = 0;

    public BankAccount(String accountNumber, String holderName,double initialBalance,  String accountType) {
        if(initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = initialBalance;
            this.accountType = accountType;
    }

    public void deposit(double amt){
        if(amt > 0){
            balance += amt;
            transactionCount++;
        }
    }

    public void withdraw(double amt){
        if(amt > 0 && amt <= balance){
            balance -= amt;
            transactionCount++;
        }
        else{
            System.out.println("cannot withdraw more than the balance..");
        }
    }

    public void transfer(BankAccount target,double amt){
        if(amt > 0 && amt <= balance){
            this.withdraw(amt);
            target.deposit(amt);
        }
        else{
            System.out.println("Transfer failed: Insufficient funds.");
        }
    }

    public void displayStatement(){
        System.out.println("***** Account Statement *****");
        System.out.println("Holder: "+holderName);
        System.out.println("Account Number: "+accountNumber);
        System.out.println("Type: "+accountType);
        System.out.println("Current Balance: "+balance);
        System.out.println("Total Transactions: "+transactionCount);
        System.out.println("******************************");
    }

}




















