class Employee{
    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int employeeCount = 0;
    
    Employee(String name, double salary){
        employeeId = nextId++;
        this.name = name;
        this.salary = salary;

        employeeCount++;
    }

    void display(){
        System.out.println("Employee ID:" + employeeId);
        System.out.println("Name:" + name);
        System.out.println("Salary:" + salary);
        System.out.println();
    }

    static void displayCount(){
        System.out.println("Total Employee Count:"+ employeeCount);
    }
}

public class EmployeePayroll{
    public static void main(String[] args){
        Employee e1 = new Employee("DEVARAJ",10000 );
        Employee e2 = new Employee("DIVYA",25000 );
        Employee e3 = new Employee("DHANU",45000 );
        Employee e4 = new Employee("EMIL",30000 );
        Employee e5 = new Employee("FARINA",40000 );
        Employee e6 = new Employee("HARISH",55000 );

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();
        e6.display();

        Employee.displayCount();


    }
}