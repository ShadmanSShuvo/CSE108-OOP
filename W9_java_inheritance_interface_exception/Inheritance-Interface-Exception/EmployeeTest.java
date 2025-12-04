// Custom exception
class InvalidPayException extends Exception {
    public InvalidPayException(String message) {
        super(message);
    }
}

// Payable interface
interface Payable {
    double calculateSalary() throws InvalidPayException;
}

// Abstract Employee class
abstract class Employee {
    protected String name;
    protected String id;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract void displayDetails();
}

// FullTimeEmployee class
class FullTimeEmployee extends Employee implements Payable {
    private double monthlySalary;

    public FullTimeEmployee(String name, String id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() throws InvalidPayException {
        if (monthlySalary < 0) {
            throw new InvalidPayException("Monthly salary cannot be negative for " + name);
        }
        return monthlySalary;
    }

    @Override
    public void displayDetails() {
        System.out.println("Full-Time Employee: " + name + ", ID: " + id);
    }
}

// ContractEmployee class
class ContractEmployee extends Employee implements Payable {
    private double hourlyRate;
    private double hoursWorked;

    public ContractEmployee(String name, String id, double hourlyRate, double hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() throws InvalidPayException {
        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new InvalidPayException("Invalid hourly rate or hours worked for " + name);
        }
        return hourlyRate * hoursWorked;
    }

    @Override
    public void displayDetails() {
        System.out.println("Contract Employee: " + name + ", ID: " + id);
    }
}

// Main class to test
public class EmployeeTest {
    public static void main(String[] args) {
        Employee[] employees = {
            new FullTimeEmployee("Alice", "E001", 5000.0),
            new ContractEmployee("Bob", "E002", 20.0, 100.0),
            new ContractEmployee("Charlie", "E003", -15.0, 50.0) // Invalid case
        };

        for (Employee emp : employees) {
            emp.displayDetails();
            try {
                System.out.println("Salary: $" + ((Payable) emp).calculateSalary());
            } catch (InvalidPayException e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }
    }
}