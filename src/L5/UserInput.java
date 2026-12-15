package L5;

import java.util.Scanner;
public class UserInput {
    static void main() {


        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Number: ");
        int num = sc.nextInt();
        System.out.println("You Entered :" + num);

        sc.nextLine();

        System.out.println("Enter a Text: ");
        String mystring = sc.nextLine();
        System.out.println("You Entered :" + mystring);



        sc.close();
    }
}
