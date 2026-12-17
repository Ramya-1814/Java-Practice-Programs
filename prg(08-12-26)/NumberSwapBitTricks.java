
public class NumberSwapBitTricks {

    // a) Swap two numbers using XOR
    static void swap(int a, int b) {

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After swapping: a = " + a + ", b = " + b);
    }

    // b) Check whether a number is a power of 2
    static boolean isPowerOfTwo(int n) {

        return n > 0 && (n & (n - 1)) == 0;
    }

    // c) Count set bits (all 32 bits, including negative numbers)
    static int countSetBits(int n) {

        int count = 0;

        while (n != 0) {

            n = n & (n - 1);
            count++;
        }

        return count;
    }

    // d) Check whether a number is odd
    static boolean isOdd(int n) {

        return (n & 1) != 0;
    }

    // e) Multiply by 8 using left shift
    static int multiplyBy8(int n) {

        return n << 3;
    }

    // e) Divide by 4 using right shift
    static int divideBy4(int n) {

        return n >> 2;
    }

    public static void main(String[] args) {

        int[] numbers = {2, 5, 8, 13, 16};

        // a) Swap
        System.out.println("----- SWAP USING XOR -----");
        swap(10, 20);

        // Test all five values
        System.out.println("\n----- BITWISE OPERATIONS -----");

        for (int n : numbers) {

            System.out.println("\nNumber: " + n);

            System.out.println("Power of 2: " + isPowerOfTwo(n));

            System.out.println("Set bits: " + countSetBits(n));

            System.out.println("Is odd: " + isOdd(n));

            System.out.println("Multiply by 8: " + multiplyBy8(n));

            System.out.println("Divide by 4: " + divideBy4(n));
        }

        // Difference between >> and >>>
        System.out.println("\n----- SIGNED AND UNSIGNED SHIFT -----");

        int negative = -8;

        System.out.println("Original number: " + negative);

        System.out.println("Using >> : " + (negative >> 1));

        System.out.println("Using >>> : " + (negative >>> 1));
    }
}
