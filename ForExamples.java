public class ForExamples {
    public static void main(String[] args) {

        // ---------------------------------------
        // 1. Simple for loop (print 1 to 5)
        // ---------------------------------------
        System.out.println("Simple for loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // ---------------------------------------
        // 2. Nested for loop (pattern printing)
        // ---------------------------------------
        System.out.println("\nNested for loop pattern:");

        for (int row = 1; row <= 3; row++) {         // outer loop
            for (int col = 1; col <= row; col++) {   // inner loop
                System.out.print("* ");
            }
            System.out.println(); // next line
        }
    }
}
