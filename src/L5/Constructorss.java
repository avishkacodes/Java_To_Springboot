package L5;

public class Constructorss {

    private String name;

    // No-Arg Constructor
    Constructorss()
    {
        name = "Avishka";
        System.out.println("Constructor called here");
    }

    //Parameterized Constructor
    Constructorss(String Lang)
    {
        name = Lang;
        System.out.println(name + " is the programming language i am learning");
    }

    static void main() {

        Constructorss con1 = new Constructorss();
        System.out.println("My name is " + con1.name);

        Constructorss con2 = new Constructorss("SpringBoot");



    }
}
