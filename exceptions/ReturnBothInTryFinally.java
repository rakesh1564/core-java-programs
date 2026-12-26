package exceptions;
//finally block does not complete normally:Exception is discarded

public class ReturnBothInTryFinally {
    static int m1(int num)
    {
        try{
            System.out.println("try block");
            System.out.println(10/0);
        }finally{
            System.out.println("finally block");
            return num*30;
        }
    }
    
    public static void main(String args[])
    {
        System.out.println(m1(20));
    }
}
