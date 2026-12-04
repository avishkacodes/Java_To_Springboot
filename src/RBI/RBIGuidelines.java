package RBI;

import java.util.Scanner;

public class RBIGuidelines {

    Scanner sc = new Scanner(System.in);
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
}

