package exceptions;
class A {

}
class B extends A{

}
public class FinallyBlockDemo {
    public static void main(String args[])
    {
        System.out.println("main method started succesfully***********");
         try {
            A a=new A();
           B b=(B)a;
        
    }catch(ClassCastException e)
    {
      System.out.println("down casting is not possible");
    }finally{
        System.out.println("finally block");
    }
    System.out.println("main method ended********************");
    }
   
   
}
