public class SmartLocker {

    static final int ENTER = 1;
    static final int LOCK = 2;
    static final int GUEST = 4;
    static final int FREEZE = 8;

    // Add permission
    static int grant(int current, int flag) {
        return current | flag;
    }

    // Remove permission
    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    // Check permission
    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    // Add or remove permission
    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    // Convert integer into permission names
    static String describe(int current) {

        String result = "";

        if (has(current, ENTER)) {
            result += "ENTER|";
        }

        if (has(current, LOCK)) {
            result += "LOCK|";
        }

        if (has(current, GUEST)) {
            result += "GUEST|";
        }

        if (has(current, FREEZE)) {
            result += "FREEZE|";
        }

        // Remove the final | symbol
        if (result.length() > 0) {
            result = result.substring(0, result.length() - 1);
        }

        return result;
    }

    public static void main(String[] args) {

        int current = 0;

        System.out.println("Initial: " + describe(current));

        // Grant ENTER
        current = grant(current, ENTER);
        System.out.println("Grant ENTER: " + describe(current));

        // Grant GUEST
        current = grant(current, GUEST);
        System.out.println("Grant GUEST: " + describe(current));

        // Toggle LOCK
        current = toggle(current, LOCK);
        System.out.println("Toggle LOCK: " + describe(current));

        // Revoke ENTER
        current = revoke(current, ENTER);
        System.out.println("Revoke ENTER: " + describe(current));
    }
}
