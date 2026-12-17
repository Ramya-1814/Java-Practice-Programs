import java.util.Scanner;
public class Years{
    static public void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Total number of Days:");
        int days = sc.nextInt();
        int years = (days/365);
        int weeks = (days%365)/7;
        days = days - ((years * 365)+(weeks * 7));
        System.out.println("Years:"+years);
        System.out.println("Weeks:"+weeks);
        System.out.println("Days:"+days);

        sc.close();
    }
    
}
