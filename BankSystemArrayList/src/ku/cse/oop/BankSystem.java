package ku.cse.oop;

import java.util.ArrayList;

public class BankSystem {
private BankAccount account;
private ArrayList<Transaction> transaction;
private ArrayList<BankAccount> accountholders;
private int currentIndex=0;
private int deleteIndex = 0;
private int transactionCount = 0;

public BankSystem(int numberOfAccounts, int numberOfTrans)
{
    this.transaction = new ArrayList<Transaction>(numberOfTrans);
    this.accountholders = new ArrayList<BankAccount>(numberOfAccounts);
}

public void addAccount(String number, String name, double initBalance){
    BankAccount account = new BankAccount(number, name, initBalance);
    this.account = account;
    this.accountholders.add(account);
    this.currentIndex++;
}

public BankAccount searchAccount(String number){
    for(BankAccount accnt: this.accountholders){
        if(accnt == null) break;
        if(accnt.getAccountNumber().equals(number)) {
            return accnt;
        }
    }
    return null;
}

public int getNumberOfCustomers(){
    return this.currentIndex;
}

public void createAccount(BankAccount account)
{
    this.account = account;
    this.accountholders.add(account);
    currentIndex++;
    System.out.println("Created account");
}



    public void deleteAccount(String accountNumber)
    {

        for(int i=0;i<this.currentIndex;i++){
            if(this.accountholders.get(i).getAccountNumber().equals(accountNumber)){
                accountholders.remove(i);
                break;
            }
        }
        this.currentIndex--;
        deleteIndex++;
        System.out.println("Account Deleted.");
    }

    public void addTransaction(String number, String type, double amount){
        this.account = searchAccount(number);
        if(type == "Deposit" ){
            performDeposit(amount);

        }
        else performWithdraw(amount);

        Transaction transac = new Transaction(number, type, amount, account.getBalance());
        this.transaction.add(transactionCount, transac);
        this.transactionCount++;

    }

    public void statement(String number)
    {
        this.account = searchAccount(number);
        if (account != null) {
            System.out.println("\nStatement For Account Number: " + number);
            for (int i = 0; i < this.transactionCount; i++) {
                if (this.transaction.get(i).getAccountNumber().equals(number)) {
                    System.out.println(this.transaction.get(i).transactionDetails());
                }
            }
        }
        else System.out.println("\nNo Account Found with number " + number);

    }




public void performDeposit(double amount){
    this.account.deposit(amount);
}

public void performWithdraw(double amount){
    this.account.withdraw(amount);

}

public void printStatement(){
    this.account.statement();
}

public void accountDetails(){
        System.out.println(this.account);
    }

    public String toString(){
        for(int i =0; i<currentIndex; i++) {
            System.out.println(accountholders.get(i));
        }
        return "";
     }

}
