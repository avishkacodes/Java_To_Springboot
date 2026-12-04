package InheritanceExample;

public class RegularUser extends User {

    RegularUser(String username, String password)
    {
        super(username, password);
    }

    public void browseProducts()
    {
        System.out.println("You are Regular User...You can Browse the Products");
    }

    @Override
    public void Dashboard()
    {
        super.Dashboard();
        System.out.println("Regular User Specialized Dashboard");
    }

    static void main() {
        RegularUser ru = new RegularUser("Smit", "2005");
        ru.browseProducts();
        ru.login();
        ru.Dashboard();
    }
}
