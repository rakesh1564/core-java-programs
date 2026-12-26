package exceptions;

public class ModifyingVariableInFinally {
    public static int display(int num)
    {
         try{
            return num;
         }finally{
            num=30;
         }
    }
    public static void main(String args[])
    {
        System.out.println(display(20));
    }   
    
}
