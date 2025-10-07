import java.util.Scanner;
public class Oldjava
{
	public static void main(String []args)
	{
       Scanner sc=new Scanner(System.in);
       System.out.println("Eneter the number of this ");
       int num1=sc.nextInt();
       if (num1%2==0)
       {
       	System.out.println("this is even");

       }
       else
       {
       	System.out.println("is odd");
       }
	}
}