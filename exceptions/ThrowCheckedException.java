package exceptions;
//Unhandled exception type IOException
public class ThrowCheckedException {
    public static void main(String args[])
    {
        try{
       throw new java.io.IOException("device error");//checked exception
        }
        catch(java.io.IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
    
}
