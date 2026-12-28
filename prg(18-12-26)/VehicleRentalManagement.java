
class Vehicle {

    int registrationNo;
    String vehicleType;

    static int totalVehicles = 0;

    // Constructor
    Vehicle(int registrationNo, String vehicleType) {

        this.registrationNo = registrationNo;
        this.vehicleType = vehicleType;

        totalVehicles++;
    }

    // Static method to compare categories
    static boolean compareCategory(Vehicle v1, Vehicle v2) {

        return v1.vehicleType.equals(v2.vehicleType);
    }
}

public class VehicleRentalManagement {

    public static void main(String[] args) {

        // Creating vehicle objects
        Vehicle v1 = new Vehicle(101, "Car");
        Vehicle v2 = new Vehicle(102, "Bike");
        Vehicle v3 = new Vehicle(103, "Car");

        // Displaying vehicle details
        System.out.println("Vehicle 1: " + v1.registrationNo + " " + v1.vehicleType);
        System.out.println("Vehicle 2: " + v2.registrationNo + " " + v2.vehicleType);
        System.out.println("Vehicle 3: " + v3.registrationNo + " " + v3.vehicleType);

        // Displaying total vehicle count
        System.out.println("Total Vehicles: " + Vehicle.totalVehicles);

        // Comparing vehicle categories
        System.out.println("Vehicle 1 and Vehicle 2: "
                + Vehicle.compareCategory(v1, v2));

        System.out.println("Vehicle 1 and Vehicle 3: "
                + Vehicle.compareCategory(v1, v3));
    }
}
