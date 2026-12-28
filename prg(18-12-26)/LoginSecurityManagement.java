
class User {

    String username;
    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    // Static block
    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
    }

    // Constructor
    User(String username) {
        this.username = username;
    }

    // Static method
    static boolean checkEligibility(User u) {
        return !u.locked && u.attempts < maxAttempts;
    }

    // Instance method
    void login(boolean correctPassword) {

        if (!checkEligibility(this)) {
            System.out.println(username + " account is locked.");
            return;
        }

        if (correctPassword) {
            System.out.println(username + " Login Successful!");
            attempts = 0;
        } 
        else {
            attempts++;
            System.out.println(username + " Incorrect Password.");
            System.out.println("Attempts: " + attempts);

            if (attempts == maxAttempts) {
                locked = true;
                System.out.println(username + " Account Locked!");
            }
        }
    }
}

public class LoginSecurityManagement {

    public static void main(String[] args) {

        User u1 = new User("Arun");
        User u2 = new User("Bala");
        User u3 = new User("Charan");

        System.out.println("\n--- Login Process ---");

        // User 1: Successful login
        u1.login(true);

        // User 2: Incorrect password
        u2.login(false);
        u2.login(false);

        // User 3: Account locking
        u3.login(false);
        u3.login(false);
        u3.login(false);

        // Checking login eligibility
        System.out.println("\n--- Eligibility Check ---");

        System.out.println("Arun: " + User.checkEligibility(u1));
        System.out.println("Bala: " + User.checkEligibility(u2));
        System.out.println("Charan: " + User.checkEligibility(u3));
    }
}
