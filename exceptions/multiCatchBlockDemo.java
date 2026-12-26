package exceptions;

public class multiCatchBlockDemo {
    public static void main(String[] args){
        int[] arr = new int[5];
        try
        {
            arr[10] = 30/0;
        }
         catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("ArrayIndexOutOfBounds Exception occurs");
        }
        catch(ArithmeticException e)
        {
            System.out.println("Arithmetic Exception occurs");
        }
       
        catch(Exception e)
        {
            System.out.println("Parent Exception occurs");
        }
    }
    

}
