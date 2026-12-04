package InheritanceExample;

public class SellerUser extends User {

    SellerUser(String username, String password)
    {
        super(username, password);
    }

    public void SellProducts()
    {
        System.out.println("You are Seller User...You can Sell the Products");
    }

    @Override
    public void Dashboard()
    {
        super.Dashboard();
        System.out.println("Seller User Specialized Dashboard");
    }

    static void main() {
        SellerUser su = new SellerUser("Tanishka", "2007");
        su.SellProducts();
        su.login();
        su.Dashboard();
    }

}
