package L5;

public class MethodOverloading {
    static void main() {
        MultiplyNumbers(9);
        MultiplyNumbers(2,7);

    }
    public static void MultiplyNumbers(int a)
    {
        int mul1 = a * 10;
        System.out.println(mul1);
    }

    public static void MultiplyNumbers(int a, int b)
    {
        int mul2 = a * b * 10;
        System.out.println(mul2);
    }
}
