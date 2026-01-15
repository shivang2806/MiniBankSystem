public class SavingAccount extends BankAccount
{

    private static final double MIN_BALANCE = 1000;

    public SavingAccount(String name, double initialBalance){
        super(name, initialBalance);
    }

    @Override
    public void withdraw(double amount){
        if(amount <= 0){
            System.out.println("Invalid withdraw amount");
            return;
        }

        if(balance - amount < MIN_BALANCE){
            System.out.println("Withdrawal denied! Minimum balance of ₹" + MIN_BALANCE + " must be maintained.");
            return ;
        }

        balance -= amount;
        System.out.println("Withdraw successfull. Remaining Balance : " + balance);

    }



}