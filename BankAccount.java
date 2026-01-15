import java.time.LocalDate;

public abstract class BankAccount implements AccountOperations 
{

    private static int accountCounter = 1000;

    private final int accountNumber;
    private String accountHolderName;
    protected double balance; // encapsulation
    private LocalDate createdDate;

    public BankAccount(String accountHolderName, double initialBalance){
        this.accountNumber = ++accountCounter;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.createdDate = LocalDate.now();
    }

    @Override
    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Invalid Deposit Amount");
            return;
        }

        balance += amount;

        System.out.println("Deposit successfull. new balance :" + balance);
    }

    @Override
    public double getBalance() // encapsulation
    {
        return balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    @Override
    public abstract void withdraw(double amount);

}