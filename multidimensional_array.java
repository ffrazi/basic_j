import java.util.Scanner;

public class multidimensional_array {

    public static void main(String[] args) {

        int rows = 3;
        int cols = 4;

        // 1️⃣ DECLARATION + DEFAULT VALUES (0)
        int[][] nums = new int[rows][cols];

        System.out.println("Default values (0):");
        printArray(nums);

        // 2️⃣ RANDOM ASSIGNMENT
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                nums[i][j] = (int)(Math.random() * 100);
            }
        }

        System.out.println("\nAfter random assignment:");
        printArray(nums);

        // 3️⃣ SCANNER INPUT
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEnter values for the matrix:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                nums[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nAfter scanner input:");
        printArray(nums);

        sc.close();
    }

    // 4️⃣ PRINT USING ENHANCED FOR LOOP
    static void printArray(int[][] arr) {
        for (int[] row : arr) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
