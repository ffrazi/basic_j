public class WhileExamples {
    public static void main(String[] args) {

        // ---------------------------------------
        // 1. Simple while loop (print 1 to 5)
        // ---------------------------------------
        int i = 1;

        System.out.println("Simple while loop:");
        while (i <= 5) {
            System.out.println(i);
            i++;
        }

        // ---------------------------------------
        // 2. Nested while loop (pattern printing)
        // ---------------------------------------
        System.out.println("\nNested while loop pattern:");

        int row = 1;

        while (row <= 3) {          // outer loop
            int col = 1;

            while (col <= row) {    // inner loop
                System.out.print("* ");
                col++;
            }

            System.out.println();   // next line
            row++;
        }
    }
}
