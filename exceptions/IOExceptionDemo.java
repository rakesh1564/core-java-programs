package exceptions;

import java.io.IOException;

//Error: IOException cannot be resolved to a type
public class IOExceptionDemo {
    public static void Display() throws IOException
    {
      System.out.println("Start program");
      throw new java.io.IOException("This is an example of throw");
    }
    public static void method2() throws IOException
    {
        Display();
    }
    public static void main(String args[]) 
    {
        try{
            method2();
        }
        catch(IOException e)
        {
            System.out.println(e.getMessage());
        }
      
    }
}
