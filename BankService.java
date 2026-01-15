import java.util.ArrayList;
import java.util.List;

public class BankService
{

    private List<BankAccount> accounts = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public void createSavingAccount(String name, double balance)
    {
        BankAccount account = new SavingAccount(name, balance);
        accounts.add(account);
        System.out.println("Savings account created successfully.");

    }

    public void createCurrentAccount(String name, double balance)
    {
        BankAccount account = new CurrentAccount(name, balance);
        accounts.add(account);
        System.out.println("Current account created successfully.");
    }

    public BankAccount findAccount(int accountNumber)
    {
        for(BankAccount account : accounts)
        {
            if(account.getAccountNumber() == accountNumber){
                return account;
            }
        }
        return null;
    }

    public void deposit(int accountNumber, double amount){
        BankAccount account = findAccount(accountNumber);
        if(account == null){
            System.out.println("Account Not Found.");
            return;
        }

        account.deposit(amount);
        transactions.add(new Transaction(accountNumber, TransactionType.DEPOSIT, amount));
    }

    public void withdraw(int accountNumber, double amount) {
        BankAccount account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Account not found");
            return;
        }

        account.withdraw(amount);
        transactions.add(new Transaction(accountNumber, TransactionType.WITHDRAW, amount));
    }

    public void getTransactions(int accountNumber){

        System.out.println( "==== Transaction Start ====" );

        for(Transaction transaction : transactions)
        {
            if(transaction.getAccountNumber() == accountNumber){
                System.out.println( transaction.toString() );
            }
        }

        System.out.println( "==== Transaction End ====" );

        return;

    }


}