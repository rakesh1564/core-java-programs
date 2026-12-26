package exceptions;
import java.io.FileReader;

public class FileNotFoundExceptionDemo {
    public static void main(String[] args) {
        try{
       FileReader fr = new FileReader("abc.txt");
        }//Unhandled exception type FileNotFoundException
     catch(java.io.FileNotFoundException e)
        {
            System.out.println(e.getMessage());
            
        }
        System.out.println("rest of the code");
    }
}