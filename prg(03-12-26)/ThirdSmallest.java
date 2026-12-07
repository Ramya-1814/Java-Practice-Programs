import java.util.Scanner;

public class ThirdSmallest{
    public static void main(String[] args){
        int[] a = new int[10];
        int smallest = Integer.MAX_VALUE;
        int secondsmallest = Integer.MAX_VALUE;
        int thirdsmallest = Integer.MAX_VALUE;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 inputs:");
        for(int i = 0; i < 5; i++){
            a[i] = sc.nextInt();
        }
        for (int i = 0 ; i < 5; i++){
            if(a[i] < smallest){
                thirdsmallest = secondsmallest;
                secondsmallest = smallest;
                smallest = a[i];
            }
            else if(a[i] < secondsmallest){
                thirdsmallest = secondsmallest;
                secondsmallest = a[i];
            }
            else if(a[i] < thirdsmallest){
                thirdsmallest = a[i];
            }
        }
        System.out.println("The Third Smallest Number is" + thirdsmallest);
        sc.close();

    }
}