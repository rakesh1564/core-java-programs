package exceptions;

public class AgeValidation {
    static void validateAge(int age)  {
        if (age < 18) {
           throw new InvalidUncheckedException("You are not eligible for voting");
        }
        System.out.println("You are eligible for seeing A rated movies");
    }
    public static void main(String[] args) {
        int age = 16; // Example age
        validateAge(age);
        System.out.println("Program continues after age validation.");
    }
}
