public class CurrentAccount extends BankAccount
{

    private static final double OVERDRAFT_LIMIT = 10000;

    public CurrentAccount(String name, double initialBalance) {
        super(name, initialBalance);
    }

    @Override
    public void withdraw(double amount)
    {
        if(amount <= 0){
            System.out.println("Invalid withdraw amount");
            return;
        }

        if(balance - amount < -OVERDRAFT_LIMIT){
            System.out.println("Withdrawal denied! Overdraft limit of ₹" + OVERDRAFT_LIMIT + " exceeded.");
            return;
        }

        balance -= amount;
        System.out.println("Withdraw successfull. Remaining Balance : " + balance);

    }


}