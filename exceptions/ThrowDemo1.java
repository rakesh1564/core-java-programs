package exceptions;
public class ThrowDemo1 {
    static void EligibilityForVote(int age)
    {
        if(age<18)
        {
            throw new IllegalArgumentException("Age is not valid to vote");
        }
        else
        {
            System.out.println("Eligible for vote");
        }
    }
    public static void main(String args[])
    {
        EligibilityForVote(13);
        System.out.println("rest of the code");
    }
}