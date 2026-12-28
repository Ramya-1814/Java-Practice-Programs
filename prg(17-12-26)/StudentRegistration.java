class Student{
    int studentID;
    String studentName;

    static int totalRegistration;

    Student(int id, String name){
        studentID = id;
        studentName = name;

        totalRegistration++;
    }

    void display(){
        System.out.println("Student ID:" + studentID);
        System.out.println("Student Name:" + studentName);
    }

    static void displayTotal(){
        System.out.println("Total Count of Registered Students:" + totalRegistration);
    }
}
public class StudentRegistration{
    public static void main(String[] args){

        Student s1 = new Student(101,"Divya");
        s1.display();

        Student s2 = new Student(102,"Riya");
        s2.display();

        Student s3 = new Student(103,"Ram");
        s3.display();

        Student s4 = new Student(104,"Dev");
        s4.display();

        Student s5 = new Student(105,"John");
        s5.display();

        Student.displayTotal();
        }
    }
