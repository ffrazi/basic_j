public class conditional_iff {

    public static void main(String[] args) {

        int a = 40, b = 25, c = 90;

        // -------------------------------
        // 1. Using ONLY if statements
        // -------------------------------
        int greatestIf = a;          // assume 'a' is greatest

        if (b > greatestIf) {
            greatestIf = b;
        }

        if (c > greatestIf) {
            greatestIf = c;
        }

        System.out.println("Greatest using IF only = " + greatestIf);


        // -------------------------------
        // 2. Using if–else (2 numbers)
        // -------------------------------
        int greatestIfElse;

        if (a > b) {
            greatestIfElse = a;
        } else {
            greatestIfElse = b;
        }

        System.out.println("Greatest using IF-ELSE = " + greatestIfElse);


        // -------------------------------
        // 3. Using if–else–if (3 numbers)
        // -------------------------------
        int greatestIfElseIf;

        if (a >= b && a >= c) {
            greatestIfElseIf = a;
        } else if (b >= a && b >= c) {
            greatestIfElseIf = b;
        } else {
            greatestIfElseIf = c;
        }

        System.out.println("Greatest using IF-ELSE-IF = " + greatestIfElseIf);


        // -------------------------------
        // 4. Using Ternary Operator
        // -------------------------------
        int greatestTernary;

        // First compare a and b
        int temp = (a > b) ? a : b;

        // Then compare result with c
        greatestTernary = (temp > c) ? temp : c;

        System.out.println("Greatest using TERNARY = " + greatestTernary);
    }
}
