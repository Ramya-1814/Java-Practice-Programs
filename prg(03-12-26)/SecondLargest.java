import java.util.Scanner;
public class SecondLargest{
    static public void main(String[] args){
        int[] arr = new int[10];
        System.out.println("Enter 5 inputs:");
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < 5; i++){
            arr[i] = sc.nextInt();
        }

        int largest = arr[0];
        int second = Integer.MIN_VALUE;
        for(int i = 1; i < 5; i++){
            if(arr[i] > largest){
                second = largest;
                largest = arr[i];
            }
            else if(arr[i] < largest && arr[i] >second){
                second = arr[i];
            }
        }
        if(second == Integer.MIN_VALUE){
            System.out.println("Second largest number does not exist");
        }
        else{
            System.out.println("Second Largest Number is " + second);
        }
        sc.close();
    }
}