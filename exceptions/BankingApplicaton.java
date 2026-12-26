package exceptions;

public class BankingApplicaton {
    static double balance = 10000.00;
    public static void withdraw(double amount) throws InsufficeintBankBalanace {
        if (amount > balance) {
            throw new InsufficeintBankBalanace("Insufficient balance. Cannot withdraw " + amount);
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        }
    }
    public static void main(String[] args) {
        try {
            withdraw(15000);
        } catch (InsufficeintBankBalanace e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
