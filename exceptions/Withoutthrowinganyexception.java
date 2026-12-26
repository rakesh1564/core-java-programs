package exceptions;

public class Withoutthrowinganyexception {
    public static void display() throws InterruptedException
    {
        try{
            throw new java.lang.InterruptedException("This is an example of throw");
        }catch(InterruptedException e)
        {
            System.out.println(e.getMessage());
        }
        
    }
    public static void main(String[] args) throws InterruptedException {
        display();
       
    }
}
