package InheritanceExample;

public class Admin extends User {

    Admin(String username, String password)
    {
        super(username, password);
    }

    public void ManageProducts()
    {
        System.out.println("You are Admin...You can Manage the Products");
    }

    @Override
    public void Dashboard()
    {
        super.Dashboard();
        System.out.println("Admin Specialized Dashboard");
    }

    static void main() {
        Admin ad = new Admin("Avishka", "1609");
        ad.login();
        ad.Dashboard();
    }
}
