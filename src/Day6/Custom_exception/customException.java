package Day6.Custom_exception;

public class customException {
    // Custom exception
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String message) {
            super(message);
        }
    }

    // Bank account class
    static class BankAccount {
        private double balance;

        BankAccount(double balance) {
            this.balance = balance;
        }

        void withdraw(double amount) throws InsufficientBalanceException {
            if (amount > balance) {
                throw new InsufficientBalanceException(
                        "Insufficient bank balance! Available balance: ₹" + balance
                );
            }

            balance -= amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: ₹" + balance);
        }
    }
}