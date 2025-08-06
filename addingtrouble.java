import java.util.*;
public class addingtrouble
{
    public static void main(String[] ad)
    {
        Scanner scan=new Scanner(System.in);
        int num1=scan.nextInt(),num2=scan.nextInt(),result=scan.nextInt();
        if((num1+num2)==result)
        {
            System.out.println("correct!");
        }
        else
        {
            System.out.println("wrong!");
        }
    }
}
