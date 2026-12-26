package exceptions;
class A
{
  public void display() throws InterruptedException
  {
      System.out.println("this methon started");
     
      System.out.println("this method ended");
  }
}
class B extends A
{
@Override
  public void display() throws InterruptedException
  {
      System.out.println("this methon started");
     
      System.out.println("this method ended");
  }
}

public class ExceptonMethodOveriding {
    B b = new B();
}
