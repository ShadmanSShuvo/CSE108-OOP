class Vehicle {
    String brand;
    int year;

    Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}

class Car extends Vehicle {
    int numDoors;

    Car(String brand, int year, int numDoors) {
        super(brand, year);
        this.numDoors = numDoors;
    }

    @Override
    void displayInfo() {
        System.out.println("Car - Brand: " + brand + ", Year: " + year + ", Doors: " + numDoors);
    }
}

class Motorcycle extends Vehicle {
    boolean hasSidecar;

    Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    void displayInfo() {
        System.out.println("Motorcycle - Brand: " + brand + ", Year: " + year + ", Has Sidecar: " + hasSidecar);
    }
}

public class VehicleHierarchy {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle("Generic", 2020);
        Car car = new Car("Toyota", 2022, 4);
        Motorcycle motorcycle = new Motorcycle("Harley", 2021, true);

        vehicle.displayInfo();
        car.displayInfo();
        motorcycle.displayInfo();
    }
}