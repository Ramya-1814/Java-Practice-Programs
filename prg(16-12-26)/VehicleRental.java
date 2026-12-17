
class Vehicle {
    String regNo, brand;
    double rent;

    // Fully specified constructor
    Vehicle(String regNo, String brand, double rent) {
        System.out.println("Vehicle constructor called");
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;
    }

    // Placeholder constructor
    Vehicle() {
        System.out.println("Empty Vehicle created");
        regNo = "Not Assigned";
        brand = "Unknown";
        rent = 0;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        System.out.println("Vehicle copied");
        regNo = v.regNo;
        brand = v.brand;
        rent = v.rent;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car(String regNo, String brand, double rent,
        int seats, boolean ac) {

        super(regNo, brand, rent);

        System.out.println("Car constructor called");

        this.seats = seats;
        this.ac = ac;
    }

    // Calculate rent
    double calculateRent(int days) {
        double total = rent * days;

        if (ac) {
            total = total + (total * 0.10);
        }

        return total;
    }

    void display(int days) {
        System.out.println("\nRegistration: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Total Rent: " + calculateRent(days));
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        // Fully specified vehicle
        Vehicle v1 = new Vehicle("TN01AB1234", "Honda", 1000);

        // Placeholder vehicle
        Vehicle v2 = new Vehicle();

        // Clone existing vehicle
        Vehicle v3 = new Vehicle(v1);

        // Create a car
        Car c1 = new Car("TN02CD5678", "Toyota",
                         2000, 5, true);

        // Calculate rent for 3 days
        c1.display(3);
    }
}
