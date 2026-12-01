package Day6.Custom_exception;

public class Main {
    public static void main(String[] args) {
        customException.BankAccount account = new customException.BankAccount(5000);

        try {
            account.withdraw(7000);
        }
        catch (customException.InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
