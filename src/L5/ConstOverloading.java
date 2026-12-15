package L5;

public class ConstOverloading {

    private String name;

    ConstOverloading()
    {
        System.out.println("----Case1----");
        name = "Avishka";
        System.out.println(name);
    }

    ConstOverloading(String age)
    {
        System.out.println("----Case2----");
        name = age;
        System.out.println(age);
    }

    static void main() {

        ConstOverloading co = new ConstOverloading();

        ConstOverloading co1 = new ConstOverloading("19");

    }
}
