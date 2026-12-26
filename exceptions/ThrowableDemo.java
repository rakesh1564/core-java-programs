package exceptions;

public class ThrowableDemo {
    public static void main(String[] args) throws ThrowableDemoException {
        try{
            throw new ThrowableDemoException("This is a custom exception");
        }
        catch(ThrowableDemoException e)
        {
            System.out.println(e.getMessage());
        }
      
    }
    
}
