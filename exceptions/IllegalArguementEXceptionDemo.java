package exceptions;

public class IllegalArguementEXceptionDemo {
    public static void Display(int age)
    {
        try{
        if(age<18)
        {
            throw new IllegalArgumentException("Age is not valid to vote");
        }
       
            System.out.println("Eligible for vote");
     
    }
    catch(IllegalArgumentException e)
    {
        System.out.println(e.getMessage());
    }
    System.out.println("program is running");
    
}
public static void main(String args[])
    {
        Display(13);
        System.out.println("rest of the code");
    }
}
