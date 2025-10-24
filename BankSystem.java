import java.util.Scanner;
public class BankSystem {
    static Scanner s=new Scanner(System.in); 
    public static void main(String args[])
    {
        double balance=0.0;
        Boolean isRunning=true;
        int choice;
        while(isRunning)
        {
        System.out.println("-------------------");
        System.out.println("WELCOME TO BANKING SYSTEM");
        System.out.println("-------------------");
        System.out.println("1. SHOW BALANCE");
        System.out.println("2. DEPOSIT");
        System.out.println("3. WITHDRAW");
        System.out.println("4. EXIT");
        System.out.println("-------------------");
        System.out.println("ENTER YOUR CHOICE");
        choice=s.nextInt();
        switch(choice)
        {
            case 1:
            showBalance(balance);
            break;
            case 2:
            balance+=deposit();
            break;
            case 3:
            balance-=withdraw(balance);
            break;
            case 4:
            isRunning=false;
            break;
            default:
            System.out.println("INVALID CHOICE!!!");
        }
    }
    System.out.println("-------------------");
    System.out.println("THANK YOU FOR USING THE BANKING SYSTEM, HAVE A NICE DAY!");
    System.out.println("-------------------");
}
static void showBalance(double balance)
{
    System.out.println(balance+" Rs");
}
static double deposit()
{
    double amount;
    System.out.println("ENTER AMOUNT YOU WANNA DEPOSIT");
    amount=s.nextDouble();
    if(amount<0)
    {
        System.out.println("AMOUNT CANNOT BE NEGATIVE");
        return 0;
    }
    else
    {
        return amount;
    }
}
static double withdraw(double balance)
    {
        double amount;
        System.out.println("ENTER AMONT YOU WANNA WITHDRAW");
        amount=s.nextDouble();
        if(amount>balance)
        {
            System.out.println("INSUFFICIENT BALANCE");
            return 0;
        }
        else if(amount<0)
        {
            System.out.println("AMOUNT CANNOT BE NEGATIVE");
            return 0;
        }
        else
            return amount;
    }
}
