
import java.util.Scanner;

class Array2
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[10];

        System.out.println("Enter 5 numbers:");

        // Get 5 inputs
        for(int i = 0; i < 5; i++)
        {
            a[i] = sc.nextInt();
        }

        System.out.println("Full array:");

        // Print all 10 elements
        for(int i = 0; i < a.length; i++)
        {
            System.out.println(a[i]);
        }
        sc.close();
    }
}
