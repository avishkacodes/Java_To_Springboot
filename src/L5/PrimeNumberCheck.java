package L5;

public class PrimeNumberCheck {
    static void main() {

        int num =9;

        if(num%1==0 && num%num==0)
        {
            System.out.println("It is a prime number");
        }
        else {
            System.out.println("Not a Prime Number");
        }
    }
}
