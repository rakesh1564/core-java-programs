package exceptions;

//        unreachable catch block for ArithmeticException. It is already handled by the catch block for ExceptionJava(553648315)

public class CatchBlockOrder {
    public static void main(String[] args) {
        int a=10;

        int b=0;
        int[] nums=new int[5];
        try{
            nums[10]=590;
            System.out.println(a/b);
        }
        catch(ArithmeticException e)  
        {
            System.out.println(e.getMessage());
        }catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println(e.getMessage());
        }
        catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
    
}
