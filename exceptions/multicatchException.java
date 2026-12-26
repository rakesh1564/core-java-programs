package exceptions;

import java.util.Scanner;
// The exception NumberFormatException is already caught by the alternative Exception

public class multicatchException {
    public static void main(String[] args)   {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter a string type data");
        String str=sc.next();
            try{
              System.out.println(str.charAt(10));
            int num=Integer.parseInt(str);
            
            System.out.println(10/num);
            }catch(java.lang.NumberFormatException | ArithmeticException | StringIndexOutOfBoundsException  e )
            {
                   System.out.println(e.getMessage());
            }
           
    }
    
}
