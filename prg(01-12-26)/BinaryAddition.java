
import java.util.Scanner;

class BinaryAddition
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter b1: ");
        String b1 = sc.nextLine();

        System.out.print("Enter b2: ");
        String b2 = sc.nextLine();

        int num1 = Integer.parseInt(b1, 2);
        int num2 = Integer.parseInt(b2, 2);

        int sum = num1 + num2;

        String binary = Integer.toBinaryString(sum);

        String octal = Integer.toOctalString(sum);

        System.out.println("Binary Addition Result: " + binary);
        System.out.println("Octal Result: " + octal);

        sc.close();
    }
}
