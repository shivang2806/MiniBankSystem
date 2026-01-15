import java.time.LocalDateTime;

public class Transaction 
{

    private static int transactionCounter = 0;

    private final int transactionId;
    private final int accountNumber;
    private final TransactionType type;
    private final double amount;
    private final LocalDateTime dateTime;

    public Transaction(int accountNumber, TransactionType type, double amount)
    {
        this.transactionId = ++transactionCounter;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now();
    }

    public int getTransactionId()
    {
        return transactionId;
    }

    public int getAccountNumber()
    {
        return accountNumber;
    }

    public TransactionType getType()
    {
        return type;
    }

    public double getAmount()
    {
        return amount;
    }

    public LocalDateTime getDAteTime()
    {
        return dateTime;
    }

    @Override
    public String toString()
    {
        return "Transaction{" + 
            "id=" + transactionId +
            ", Account=" + accountNumber +
            ", type=" + type +
            ", amount=" + amount +
            ", dateTime=" + dateTime +
            '}';
    }


}