public class IsArmstrongNum {
    static void main() {
            System.out.println(isArmstrongNum(1654));
    }

    public static void printArmstrongNum(int lo, int hi)
    {
        for(int n=lo;n <=hi; n++)
        {

        }
    }

    public static boolean isArmstrongNum(int n)
    {
        int cod = countDigits(n);
        int on = n;
        int sum = 0;

        while(n>0)
        {
            int rem = n%10;
            sum += Math.pow(rem,cod);
            n /= 10;
        }
        return sum == on;
    }

    public static int countDigits(int n) {
        int cod = 0;
        while(n>0)
        {
            n=n/10;
            n++;
        }
        return cod;
    }



}
