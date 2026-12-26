package exceptions;

import java.util.Scanner;

public class ArithmeticExceptionDemo{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        try{
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=a/b;
        System.out.println("Result: "+c);
        }
        
        catch(java.util.InputMismatchException e)

        {
          
            System.out.println("Invalid input! Please enter integers only.");
        }
    catch(ArithmeticException e)
        {
            System.out.println(e.getMessage());
            System.out.println(e.toString());
            e.printStackTrace();
         }
    }
}
