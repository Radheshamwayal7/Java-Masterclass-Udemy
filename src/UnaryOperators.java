public class UnaryOperators {
    public static void main(String[] args) {

        int a = 10;

        // 1. Unary Plus (+)
        // Returns the positive value.
        // Output: 10
        // int result = +a;
        // System.out.println(result);


        // 2. Unary Minus (-)
        // Changes the sign of the value.
        // Output: -10
        // int result = -a;
        // System.out.println(result);


        // 3. Pre-Increment (++a)
        // Increases the value first, then uses it.
        // Output: 11
        // int result = ++a;
        // System.out.println(result);


        // 4. Pre-Decrement (--a)
        // Decreases the value first, then uses it.
        // Output: 9
        // int result = --a;
        // System.out.println(result);


        // 5. Post-Increment (a++)
        // Uses the current value first, then increases it.
        // Output: 10
        // int result = a++;
        // System.out.println(result);


        // 6. Post-Decrement (a--)
        // Uses the current value first, then decreases it.
        // Output: 10
        // int result = a--;
        // System.out.println(result);


        // 7. Logical NOT (!)
        // Reverses the boolean value.
        // Output: false
        // boolean isJavaEasy = true;
        // System.out.println(!isJavaEasy);


        // 8. Bitwise Complement (~)
        // Reverses all binary bits (0 becomes 1, 1 becomes 0).
        // Formula: ~(n) = -(n + 1)
        // Output: -11
        System.out.println(~a);

    }
}