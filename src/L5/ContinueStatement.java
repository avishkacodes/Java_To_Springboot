package L5;

public class ContinueStatement
{
    static void main()
    {
//        for(int i =1;i<=100;i++)
//        {
//            if(i>45 && i<67)
//            {
//                continue;
//            }
//            System.out.println(i);
//        }


        int i =1,j=1;
        for(i=1;i<=30;i++) {

            while (i <= 22) {
                System.out.println("Outer loop:" + i);
                while (j <= 9) {
                    if (j == 5) {
                        j++;
                        continue;
                    }
                    System.out.println("Inner loop:" + j);
                    j++;
                }
                i++;
            }
        }
    }
}
