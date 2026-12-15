package L5;

public class FunctionJava {
    static void main() {
        System.out.println("Hello Bot");
        greetingBot();
        System.out.println("Good");
        System.out.println("Seen you soon...");
        int res = AddNumbers(20,10);
        System.out.println(res);

    }

    public static int AddNumbers(int a, int b)
    {
        System.out.println(a);
        System.out.println(b);
        int sum = a + b;
        return sum;
    }

    public static void greetingBot()
    {
        System.out.println("Hey beautiful!!");
        System.out.println("how are you doing?");

    }
}
