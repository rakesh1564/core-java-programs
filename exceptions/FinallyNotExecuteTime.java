package exceptions;

public class FinallyNotExecuteTime {
    public static void main(String args[])
    {
        try{
            System.out.println("try block");
            Runtime.getRuntime().halt(0);
        }finally{
            System.out.println("finally block");
        }
    }
}
