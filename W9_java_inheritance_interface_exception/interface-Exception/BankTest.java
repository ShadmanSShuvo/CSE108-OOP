// Custom exception for invalid transactions
class InvalidTransactionException extends Exception {
    public InvalidTransactionException(String message) {
        super(message);
    }
}

// Custom exception for insufficient balance
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

// Transactable interface
interface Transactable {
    void deposit(double amount) throws InvalidTransactionException;
    void withdraw(double amount) throws InvalidTransactionException, InsufficientBalanceException;
}

// BankAccount class
class BankAccount implements Transactable {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    @Override
    public void deposit(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.println("Deposited $" + amount + " to account " + accountNumber + ". New balance: $" + balance);
    }

    @Override
    public void withdraw(double amount) throws InvalidTransactionException, InsufficientBalanceException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance for withdrawal. Current balance: $" + balance);
        }
        balance -= amount;
        System.out.println("Withdrawn $" + amount + " from account " + accountNumber + ". New balance: $" + balance);
    }
}

// Main class to test transactions
public class BankTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("12345", 1000.0);

        try {
            account.deposit(500.0); // Valid deposit
            account.withdraw(200.0); // Valid withdrawal
            account.deposit(-50.0); // Should throw InvalidTransactionException
        } catch (InvalidTransactionException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            account.withdraw(2000.0); // Should throw InsufficientBalanceException
        } catch (InvalidTransactionException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}