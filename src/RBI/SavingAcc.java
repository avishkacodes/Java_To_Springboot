package RBI;

class SavingAcc extends RBIGuidelines.BankAcc {

    SavingAcc(String AccountNumber, int AccountBalance)
    {
        super(AccountNumber, AccountBalance);
    }

    @Override
    void deposit(int Amount)
    {
//        System.out.println("Entr Your Account Number : ");
//        System.out.println("Enter Old Amount:" + AccountBalance);
        System.out.println("Enter deposit Amount:" +Amount);

        AccountBalance = AccountBalance +Amount;

        System.out.println("New Balance: "+ AccountBalance);
    }
    @Override
    void withdraw(int Amount)
    {
//        System.out.println("Enter Your Account Number : ");

//        System.out.println("Enter Old Amount:" + AccountBalance);
        System.out.println("Enter Withdrawl Amount:" + Amount);


        if(Amount>=AccountBalance)
        {
            System.out.println("Insufficient Balance....Pleas Deposit the money first");
        }
        else
        {
            AccountBalance = AccountBalance - Amount;
        }

        System.out.println("New Balance: "+ AccountBalance);

    }

    static void main() {
        SavingAcc sa = new SavingAcc("SH1234",120000);
        sa.deposit(500);
        sa.withdraw(133000);
    }

}


















