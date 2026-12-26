package exceptions;
class Myresource  implements AutoCloseable{
    public void doSomeThing()
    {
        System.out.println("this a do something methos");
    }
    public void close() 
    {
         System.out.println("this is a close method");
    }
    
}
public class AutoCloseable1 {
    public static void main(String[] args) {
        try(Myresource m = new Myresource())
        {
            m.doSomeThing();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}