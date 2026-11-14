package ku.cse.oop;

public class MainSystem {

    public static void main(String args[]){
        BankSystem banksys = new BankSystem(10,10); //Maximum 10 accounts
        banksys.addAccount("00011", "Jhon", 100);
        banksys.accountDetails();
        banksys.addAccount("00022", "Bob", 250);
        banksys.accountDetails();







        BankAccount baccount1 = new BankAccount("00055", "Rob", 100);
        banksys.createAccount(baccount1);
        banksys.accountDetails();
        banksys.deleteAccount("00055");

        System.out.println("\nAll Accounts");
        System.out.println(banksys);


        banksys.addTransaction("00011", "Deposit", 1000.0);
        banksys.addTransaction("00011", "Deposit", 1000.0);
        banksys.addTransaction("00011", "Withdrawn", 1000.0);

        banksys.addTransaction("00022", "Deposit", 1000.0);
        banksys.addTransaction("00022", "Deposit", 1000.0);
        banksys.addTransaction("00022", "Withdrawn", 1000.0);

        banksys.statement("00011");
        banksys.statement("00033");

    }
}
