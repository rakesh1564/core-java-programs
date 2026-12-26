package exceptions;
import java.util.Scanner;

public class EligibilityForVoting {
   static  InvalidException e = new InvalidException("You are not eligible for voting");
    public static void VoteEligibility(int age) throws InvalidException
    {
        if(age<18)
        {
           throw e;
        }
        else
        {
            System.out.println("You are eligible for voting");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        try {
            VoteEligibility(age);
        } catch (InvalidException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        finally {
            sc.close();
        }
    }
    

}
