package exceptions;
//nhandled exception type InterruptedExceptionJa
public class ThrowSDemo1 {
  public static void Display()
  {
    
      try{
          Thread.sleep(1000);
          System.out.println("Start program");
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
