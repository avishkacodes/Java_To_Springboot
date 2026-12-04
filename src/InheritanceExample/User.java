package InheritanceExample;

public class User {

    private String username;
    private String password;

    User(String username, String password)
    {
        this.username = username;
        this.password = password;
    }

    public void login()
    {
        System.out.println("Your Username :" + username);
        System.out.println("Your password :" + password);
        System.out.println("Successfully Logged In..Welcome");
    }

    public void Dashboard()
    {
        System.out.println(username + "'s Dashboard");
    }

}
