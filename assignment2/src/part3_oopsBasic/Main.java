package part3_oopsBasic;

public class Main {
    static void main(String[] args) {

        BankAccount ac1 = new BankAccount("BA-101","Ram",2000.0, "Savings");
        BankAccount ac2 = new BankAccount("BR-102","Shyam",4000.0, "Current");

        System.out.println("Initial Transactions");
        ac1.deposit(400.0);
        ac2.withdraw(200.0);
        ac1.transfer(ac2,100.0);
        ac2.deposit(50.0);
        ac1.withdraw(50.0);

        ac1.displayStatement();
        ac2.displayStatement();
    }
}
