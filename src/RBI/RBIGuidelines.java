package RBI;

import java.util.Scanner;

public class RBIGuidelines {


    private String AccountNumber;
    public int AccountBalance;

    static abstract class BankAcc {
        protected String AccountNumber;
        protected int AccountBalance;

        BankAcc(String AccountNumber, int AccountBalance) {
            this.AccountNumber = AccountNumber;
            this.AccountBalance = AccountBalance;
        }

        abstract void deposit(int Amount);

        abstract void withdraw(int Amount);

    }

    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Entr Your Account Number : ");
        String AccountNumber = sc.nextLine();

        System.out.println("Enter Your Amount Balance :");
        int AccountBalance = sc.nextInt();


    }
}

