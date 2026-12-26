package exceptions;

import java.io.File;

public class MultipleThrowsException {
    public static void method1() throws java.io.IOException
    {
       File f =new File("C:\\Users\\RAKESH KUNDE\\OneDrive\\Desktop\\c programs\\test.txt");
      f.createNewFile();

    }
    public static void method2() throws java.io.IOException
    {
        method1();
    }
   public static void main(String args[]) throws java.io.IOException
    {
       method2();
    }
}
