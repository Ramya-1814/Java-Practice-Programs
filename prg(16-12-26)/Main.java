
class Employee {
    int id;
    String name;
    double basicSalary;

    // Default constructor
    Employee() {
    }

    // Method to fill employee details
    void setDetails(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    // Default constructor
    Manager() {
    }

    void setManagerDetails(double bonusPercentage, int teamSize) {
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    double calculateSalary() {
        double bonus = basicSalary * bonusPercentage / 100;
        return basicSalary + bonus;
    }

    void displayManager() {
        display();

        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class Main {
    public static void main(String[] args) {

        // Manager with full details
        Manager m1 = new Manager();

        m1.setDetails(101, "Arun", 50000);
        m1.setManagerDetails(20, 5);

        System.out.println("Manager 1 Details:");
        m1.displayManager();

        // Manager registered without details
        Manager m2 = new Manager();

        System.out.println("\nManager 2 Details (Before filling):");
        m2.displayManager();

        // Filling details later
        m2.setDetails(102, "Priya", 40000);
        m2.setManagerDetails(10, 3);

        System.out.println("\nManager 2 Details (After filling):");
        m2.displayManager();
    }
}
