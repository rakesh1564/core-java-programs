package exceptions;

public class ExceptionPropagationDemo{
    public static void  m1() throws java.io.IOException
    {
        throw new java.io.IOException("This is an example of throw");
    }
    public static void m2() throws java.io.IOException
    {
        m1();
    }
    public static void m3() throws java.io.IOException
    {
        m2();
    }
    public static void main(String args[]) 
    {
        try{
                m3();
        }
        catch(java.io.IOException e)
        {
            System.out.println(e.getMessage());
        }
       
    }
    
}
