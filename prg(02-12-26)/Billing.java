
import java.util.Scanner;

class Billing {

    // Convert rupees into paise without using double
    static long toPaise(String rupees) {

        rupees = rupees.trim();

        String[] parts = rupees.split("\\.", -1);

        long whole = Long.parseLong(parts[0]);

        long fraction = 0;

        if (parts.length > 1) {

            if (parts[1].length() > 2 || parts[1].isEmpty()) {
                throw new IllegalArgumentException("Invalid amount");
            }

            fraction = Long.parseLong(parts[1]);

            if (parts[1].length() == 1) {
                fraction = fraction * 10;
            }
        }

        return whole * 100 + fraction;
    }

    // Apply discount and round to nearest paisa
    static long applyDiscount(long paise, int percent) {

        long discount = (paise * percent + 50) / 100;

        return paise - discount;
    }

    // Add GST and round to nearest paisa
    static long addGst(long paise, int rate) {

        long gst = (paise * rate + 50) / 100;

        return paise + gst;
    }

    // Convert paise into readable rupees
    static String format(long paise) {

        long rupees = paise / 100;

        long remainingPaise = paise % 100;

        return String.format(
            java.util.Locale.ROOT,
            "Rs. %d.%02d",
            rupees,
            remainingPaise
        );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Demonstrate exact 0.1 + 0.2
        long a = toPaise("0.1");
        long b = toPaise("0.2");

        long sum = a + b;

        System.out.println("0.1 + 0.2 = " + format(sum));

        // Get three item prices
        long total = 0;

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter price of item " + i + ": ");

            String price = sc.next();

            total = total + toPaise(price);
        }

        System.out.println("\nOriginal Total: " + format(total));

        // Apply 12% discount
        long afterDiscount = applyDiscount(total, 12);

        System.out.println("After 12% Discount: "
                           + format(afterDiscount));

        // Add 18% GST
        long finalAmount = addGst(afterDiscount, 18);

        System.out.println("After 18% GST: "
                           + format(finalAmount));

        sc.close();
    }
}
