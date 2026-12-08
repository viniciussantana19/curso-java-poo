package application;

import model.entities.Account;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account number: ");
        Integer accountNumber = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter account holder: ");
        String name = sc.nextLine();

        System.out.println("Is there a initial deposit (s/n):");
        String decision = sc.nextLine();

        Account account;

        if (decision.equals("s")){
            System.out.println("Enter initial deposit value: ");
            Double value = sc.nextDouble();
            account = new Account(accountNumber,name,value);
        }else{
            account = new Account(accountNumber,name);
        }

        System.out.println("Account data:");
        System.out.println(account);

        System.out.println("Enter a deposit value: ");
        Double deposit = sc.nextDouble();
        account.deposit(deposit);

        System.out.println("Account data update:");
        System.out.println(account);

        System.out.println("Enter a withdraw value: ");
        Double withdraw = sc.nextDouble();
        account.withdraw(withdraw);

        System.out.println("Account data update:");
        System.out.println(account);

    }
}
