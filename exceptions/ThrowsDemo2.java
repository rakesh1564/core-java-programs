package exceptions;

public class ThrowsDemo2 {
    public static void Display()
    {
        try{
            Thread.sleep(1000);
        }
        catch(InterruptedException e)
        {
            System.out.println("Exception occurred");
        }
    }
    public static void main(String args[])
    {
        Display();
        System.out.println("rest of the code");
    }
}
