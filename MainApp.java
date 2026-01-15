import java.util.Scanner;

public class MainApp
{

    public static void main(String[] args)
    {

        BankService bankService = new BankService();
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n===== MINI BANKING SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Get Transactions");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter name: ");
                    sc.nextLine();
                    String sName = sc.nextLine();
                    System.out.println("Enter initial Balance: ");
                    double sBal = sc.nextDouble();
                    bankService.createSavingAccount(sName, sBal);
                    break;

                case 2:
                    System.out.println("Enter name: ");
                    sc.nextLine();
                    String cName = sc.nextLine();
                    System.out.println("Enter initial Balance: ");
                    double cBal = sc.nextDouble();
                    bankService.createCurrentAccount(cName, cBal);
                    break;

                case 3:
                    System.out.println("Enter AccountNumber: ");
                    int dAcc = sc.nextInt();
                    System.out.println("Enter Deposit Amount: ");
                    double sAmt = sc.nextDouble();
                    bankService.deposit(dAcc, sAmt);
                    break;

                case 4:
                    System.out.println("Enter AccountNumber: ");
                    int wAcc = sc.nextInt();
                    System.out.println("Enter Withdraw Amount: ");
                    double wAmt = sc.nextDouble();
                    bankService.withdraw(wAcc, wAmt);
                    break;

                case 5:
                    System.out.println("Enter AccountNumber: ");
                    int tAcc = sc.nextInt();
                    bankService.getTransactions(tAcc);
                    break;

                case 6:
                    System.out.println("Thank you for using Mini Banking System");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Option");
            }
        }

    }

}