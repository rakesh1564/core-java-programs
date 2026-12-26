package exceptions;

public class ExceptionPropagation {
    public void Display() throws java.io.IOException
    {
        System.out.println("Start program");
        throw new java.io.IOException("This is an example of throw");
    }
   

}
