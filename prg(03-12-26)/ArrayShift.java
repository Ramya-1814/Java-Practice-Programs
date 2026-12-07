
import java.util.Scanner;

public class ArrayShift {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] a = new int[5];

        System.out.println("Enter 5 array elements:");

        for (int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Left Shift OR Results:");

        for (int i = 0; i < 4; i++) {
            int result = (a[i] << 1) | a[i + 1];
            System.out.println(result);
        }

        System.out.println("Right Shift OR Results:");

        for (int i = 0; i < 4; i++) {
            int result = (a[i] >> 1) | a[i + 1];
            System.out.println(result);
        }

        sc.close();
    }
}
