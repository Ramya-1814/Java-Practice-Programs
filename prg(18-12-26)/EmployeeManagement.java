class Employee{
    int employeeID;
    String employeeName;

    Employee(int id, String name){
        employeeID = id;
        employeeName = name;
    }

    protected double calculateSalary(){
        return 0;
    }
}

class PermanentEmployee extends Employee{
    double basicSalary;

    PermanentEmployee(int id, String name, double salary){
        super(id,name);
        basicSalary = salary;
    }

    @Override
    protected double calculateSalary(){
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee{
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days,double wage){
        super(id,name);
        workingDays = days;
        dailyWage = wage;
    }

    @Override
    protected double calculateSalary(){
        return workingDays * dailyWage;
    }
}

class Intern extends Employee{
    Intern(int id, String name){
        super(id,name);
    }

    @Override
    protected double calculateSalary(){
        return 12000;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(101, "Arun", 20000);
        System.out.println("Employee ID: " + e.employeeID);
        System.out.println("Employee Name: " + e.employeeName);
        System.out.println("Permanent Salary: Rs." + e.calculateSalary());

        System.out.println();

        e = new ContractEmployee(102, "Bala", 20, 500);
        System.out.println("Employee ID: " + e.employeeID);
        System.out.println("Employee Name: " + e.employeeName);
        System.out.println("Contract Salary: Rs." + e.calculateSalary());

        System.out.println();

        e = new Intern(103, "Divya");
        System.out.println("Employee ID: " + e.employeeID);
        System.out.println("Employee Name: " + e.employeeName);
        System.out.println("Intern Stipend: Rs." + e.calculateSalary());
    }
}