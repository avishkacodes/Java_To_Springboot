package L5;

public class ThisExample {

    private String FirstName;

    private String LastName;

    ThisExample(String f, String l)
    {
        this.FirstName = f;
        this.LastName = l;

        System.out.println(FirstName + " " + LastName);
    }

    static void main() {

        ThisExample t =new ThisExample("Aarush", "Gaykar");

    }
}
