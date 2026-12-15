package L5;

public class FibonacciNumberWhile
{
    static void main()
    {
        int n = 13;

        int a = 0;
        int b = 1;

        int count = 0;

        while(count <= n+1)
        {
            System.out.println(a);
            int sum = a+ b;
            a =b;
            b =sum;

            count = count  + 1;
        }

    }
}
