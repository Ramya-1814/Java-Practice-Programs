
public class SafeMath {

    // Method 1: Safe Addition
    static int add(int a, int b) {

        long result = (long) a + b;

        if (result > Integer.MAX_VALUE ||
            result < Integer.MIN_VALUE) {

            throw new ArithmeticException("Addition overflow");
        }

        return (int) result;
    }


    // Method 2: Safe Multiplication
    static int multiply(int a, int b) {

        long result = (long) a * b;

        if (result > Integer.MAX_VALUE ||
            result < Integer.MIN_VALUE) {

            throw new ArithmeticException("Multiplication overflow");
        }

        return (int) result;
    }


    // Method 3: Safe Byte Conversion
    static byte toByte(int value) {

        if (value > Byte.MAX_VALUE ||
            value < Byte.MIN_VALUE) {

            throw new ArithmeticException("Byte conversion overflow");
        }

        return (byte) value;
    }


    // Main Method
    public static void main(String[] args) {

        // Testing Addition
        try {
            System.out.println("Addition: " +
                add(Integer.MAX_VALUE, 1));
        }
        catch (ArithmeticException e) {
            System.out.println("Addition Error: " + e.getMessage());
        }


        // Testing Multiplication
        try {
            System.out.println("Multiplication: " +
                multiply(100000, 100000));
        }
        catch (ArithmeticException e) {
            System.out.println("Multiplication Error: " + e.getMessage());
        }


        // Testing Byte Conversion
        try {
            System.out.println("Byte Conversion: " +
                toByte(200));
        }
        catch (ArithmeticException e) {
            System.out.println("Byte Conversion Error: " + e.getMessage());
        }
    }
}
