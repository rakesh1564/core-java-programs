package exceptions;
import java.util.InputMismatchException;
import java.util.Scanner;
public class InputMissMatchExceptionDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        try {
            int num=sc.nextInt();
            System.out.println("You entered: "+num);
        } catch (InputMismatchException e) {
            System.out.println("Input Mismatch Exception occurred: Please enter a valid integer.");
        } catch (Throwable e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            sc.close();
        }
    }

}
