package L5;

public class StackMemory {

    static void main() {

        System.out.println("-------Case1--------");
        System.out.println("hello there!!");
        greetings();
        askquery();

        System.out.println("-------Case2--------");
        int defaultVal = 2;
        defaultVal = MultiTwo(defaultVal);
        defaultVal = MultiFour(defaultVal);
        System.out.println(defaultVal);


    }
    public static int MultiFour(int val) {
        val = val * 4;
        return val;
    }

    public static int MultiTwo(int val) {

        val = val * 2;
        return val;
    }

    private static void askquery() {
        System.out.println("how are you doing?");
    }

    private static void greetings() {
        System.out.println("Hello, Welcome");
    }

}
