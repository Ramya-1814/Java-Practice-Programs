import java.util.Scanner;

public class SumArray {
    static public void main(String[] args){
        int[] a = new int[10];
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 Inputs:");
        for(int i=0;i<5;i++){
            a[i] = sc.nextInt();
        }

        System.out.print("The Sum of Array:");
        for(int i = 0;i<5;i++){
            sum = sum + a[i];
        }
        System.out.println(sum);
        sc.close();
    }
}
