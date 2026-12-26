package exceptions;
import java.io.IOException;
//Unreachable catch block for IOException. This exception is never thrown from the try statement body
public class CheckedExceptionDemo10 {
    public static void main(String[] args) {
        try {
           System.out.println("hello world");
        } catch (Throwable e) {
           System.out.println("Exception occurred: ");
        }
    }
}
