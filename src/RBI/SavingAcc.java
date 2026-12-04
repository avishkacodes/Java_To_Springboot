package RBI;

class SavingAcc extends RBIGuidelines.BankAcc {

    SavingAcc(String AccountNumber, int AccountBalance)
    {
        super(AccountNumber, AccountBalance);
    }


//    private int WithdrawlAmt, DepositAmt;
    void deposit(int Amount)
    {

        System.out.println("Enter Old Amount:" + AccountBalance);
        System.out.println("Enter deposit Amount:" +Amount);

        AccountBalance = AccountBalance +Amount;

        System.out.println("New Balance: "+ AccountBalance);
    }

    void withdraw(int Amount)
    {
        System.out.println("Enter Old Amount:" + AccountBalance);
        System.out.println("Enter Withdrawl Amount:" + Amount);

        AccountBalance = AccountBalance - Amount;

        System.out.println("New Balance: "+ AccountBalance);

    }

}


















