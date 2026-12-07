
import java.util.Scanner;

public class CountingSteps {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read the total number of steps
        System.out.println("Enter the number of steps:");
        int n = sc.nextInt();

        // Read the sequence of steps
        System.out.print("Enter the sequence of steps:");
        String path = sc.next();

        // Initially, Gary is at sea level
        int altitude = 0;

        // Initially, no valleys are completed
        int valleys = 0;

        // Process every step
        for (int i = 0; i < n; i++) {

            char step = path.charAt(i);

            // Update altitude
            if (step == 'U') {
                altitude++;
            } else {
                altitude--;
            }

            // Check whether a valley is completed
            if (step == 'U' && altitude == 0) {
                valleys++;
            }
        }

        // Print the total number of valleys
        System.out.println(valleys);

        sc.close();
    }
}
