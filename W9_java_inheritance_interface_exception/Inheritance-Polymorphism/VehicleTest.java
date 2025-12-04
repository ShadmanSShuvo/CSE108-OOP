// Abstract class Vehicle
abstract class Vehicle {
    protected String brand;
    protected double fuelCapacity;

    public Vehicle(String brand, double fuelCapacity) {
        this.brand = brand;
        this.fuelCapacity = fuelCapacity;
    }

    // Abstract methods
    public abstract void start();
    public abstract void stop();
    public abstract double calculateFuelEfficiency(double distance, double fuelUsed);
}

// Car class
class Car extends Vehicle {
    public Car(String brand, double fuelCapacity) {
        super(brand, fuelCapacity);
    }

    @Override
    public void start() {
        System.out.println(brand + " Car is starting with a smooth engine sound.");
    }

    @Override
    public void stop() {
        System.out.println(brand + " Car has stopped.");
    }

    @Override
    public double calculateFuelEfficiency(double distance, double fuelUsed) {
        return distance / fuelUsed;
    }
}

// Motorcycle class
class Motorcycle extends Vehicle {
    public Motorcycle(String brand, double fuelCapacity) {
        super(brand, fuelCapacity);
    }

    @Override
    public void start() {
        System.out.println(brand + " Motorcycle is starting with a loud rev.");
    }

    @Override
    public void stop() {
        System.out.println(brand + " Motorcycle has stopped.");
    }

    @Override
    public double calculateFuelEfficiency(double distance, double fuelUsed) {
        return (distance / fuelUsed) * 1.10; // 10% bonus
    }
}

// Main class to demonstrate polymorphism
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("Toyota", 50.0),
            new Motorcycle("Honda", 20.0)
        };

        for (Vehicle vehicle : vehicles) {
            vehicle.start();
            System.out.println("Fuel Efficiency: " + vehicle.calculateFuelEfficiency(100, 5) + " km/l");
            vehicle.stop();
            System.out.println();
        }
    }
}