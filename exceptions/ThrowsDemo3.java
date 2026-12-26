package exceptions;

public class ThrowsDemo3 {
    public static void Display() throws InterruptedException
    {
        Thread.sleep(1000);
        System.out.println("Start program");
    }
    public static void main(String args[]) throws InterruptedException
    {
        Display();
        System.out.println("rest of the code");
    }
}
