package RBI;

class SavingAcc extends RBIGuidelines.BankAcc {

    SavingAcc(String AccountNumber, int AccountBalance)
    {
        super(AccountNumber, AccountBalance);
    }


    private int WithdrawlAmt, DepositAmt;
    void deposit()
    {

        System.out.println("Enter Old Amount:" + AccountBalance);
        System.out.println("Enter deposit Amount:" + DepositAmt);

        AccountBalance = AccountBalance + DepositAmt;

        System.out.println("New Balance: "+ AccountBalance);
    }

    void withdraw()
    {
        System.out.println("Enter Old Amount:" + OldAmt);
        System.out.println("Enter Withdrawl Amount:" + WithdrawlAmt);

        NewAmt = OldAmt - WithdrawlAmt;

        System.out.println("New Balance: "+ NewAmt);

    }

}
