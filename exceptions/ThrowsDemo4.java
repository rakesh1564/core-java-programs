package exceptions;
// Error: Unhandled exception type InterruptedException
public class ThrowsDemo4 {
    public static void  display() throws InterruptedException
    {
        System.out.println("this methon started");
        // throw new java.lang.InterruptedException("This is an example of throw");
        System.out.println("this method ended");
    }
    public static void main(String[] args)  throws InterruptedException{

        display();
       
    }
}
