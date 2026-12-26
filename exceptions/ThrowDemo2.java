package exceptions;

public class ThrowDemo2 {
    public static void main(String args[])
    {
       ArithmeticException arr=new ArithmeticException("This is an example of throw");
       try{
              throw arr;
         }
         catch(ArithmeticException e)
         {
              System.out.println(e.getMessage());
             
      
    }
    System.out.println("rest of the code");
}
}
