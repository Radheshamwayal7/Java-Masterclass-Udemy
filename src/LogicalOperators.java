public class LogicalOperators {
    public static void main(String[] args) {

        int a = 50;
        int b = 70;

        // 1. Logical AND (&&)
        // Both conditions must be true.
        // Output: Both conditions are satisfied.
        if ((a < b) && (a <= 60)) {
            System.out.println("Both conditions need to be satisfied for the result!");
        }


        // 2. Logical OR (||)
        // At least one condition must be true.
        // Output: One condition needs to be true.
        if ((a != b) || (b > a)) {
            System.out.println("One condition needs to be true for the result.");
        }


        // 3. Logical NOT (!)
        // Reverses the boolean value.
        // Output: Reversed the value.
        boolean result = false;

        if (!result) {
            System.out.println("Reversed the value.");
        }

    }
}