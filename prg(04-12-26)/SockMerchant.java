import java.util.Scanner;

public class SockMerchant {

    // MAIN METHOD FIRST
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of socks:");
        int n = sc.nextInt();

        int[] ar = new int[n];

        System.out.println("Enter sock colors:");

        for (int i = 0; i < n; i++) {
            ar[i] = sc.nextInt();
        }

        int result = sockMerchant(n, ar);

        System.out.println("Total matching pairs: " + result);

        sc.close();
    }

    // SOCKMERCHANT METHOD SECOND
    static int sockMerchant(int n, int[] ar) {

        int count = 0;

        boolean[] paired = new boolean[n];

        for (int i = 0; i < n; i++) {

            if (paired[i] == false) {

                for (int j = i + 1; j < n; j++) {

                    if (ar[i] == ar[j] && paired[j] == false) {

                        count++;

                        paired[i] = true;
                        paired[j] = true;

                        break;
                    }
                }
            }
        }

        return count;
    }
}