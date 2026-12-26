package exceptions;

public class ThrowExceptionDemo2 {
    public static void Display(int age)
    {
        if(age<18)
        {
            throw new ArithmeticException("Age is not valid to vote");
        }
        else
        {
            System.out.println("Eligible for vote");
        }
        System.out.println("program is running");
    }
    public static void main(String args[])
    {
        try{
            Display(13);
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.getMessage());
            System.out.println(e.toString());
            e.printStackTrace();
        }
        System.out.println("rest of the code");
    }
}
