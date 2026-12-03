
import java.util.Scanner;

class HexaSubtraction
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter h1: ");
        String h1 = sc.nextLine();

        System.out.print("Enter h2: ");
        String h2 = sc.nextLine();

        int num1 = Integer.parseInt(h1, 16);
        int num2 = Integer.parseInt(h2, 16);

        int result = num1 - num2;

        System.out.println("Decimal result: " + result);

        sc.close();
    }
}
