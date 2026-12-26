package exceptions;

public class ReturnWIthFinally {
    static int m1(int num)
    {
        try{
            System.out.println("try block");
            return num;
        }finally{
            System.out.println("finally block");
        }
    }
    public static void main(String args[])
    {
        System.out.println(m1(20));
    }
}
