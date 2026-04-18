public class jagged_3d
{
    public static void main(String[] args)
    {
        // -----------------------------
        // 1️⃣ 2D JAGGED ARRAY
        // -----------------------------
        int[][] nums = new int[3][];   // jagged 2D array

        nums[0] = new int[3];
        nums[1] = new int[4];
        nums[2] = new int[2];

        // random assignment
        for (int i = 0; i < nums.length; i++)
        {
            for (int j = 0; j < nums[i].length; j++)
            {
                nums[i][j] = (int)(Math.random() * 10);
            }
        }

        System.out.println("2D Jagged Array:");
        // enhanced for-loop printing
        for (int[] row : nums)
        {
            for (int val : row)
            {
                System.out.print(val + " ");
            }
            System.out.println();
        }

        // -----------------------------
        // 2️⃣ 3D JAGGED ARRAY
        // -----------------------------
        int[][][] cube = new int[2][3][4];   // jagged 3D array

        // random assignment
        for (int i = 0; i < cube.length; i++)
        {
            for (int j = 0; j < cube[i].length; j++)
            {
                for (int k = 0; k < cube[i][j].length; k++)
                {
                    cube[i][j][k] = (int)(Math.random() * 10);
                }
            }
        }

        System.out.println("\n3D Jagged Array:");
        // enhanced for-loop printing
        for (int[][] layer : cube)
        {
            for (int[] row : layer)
            {
                for (int val : row)
                {
                    System.out.print(val + " ");
                }
                System.out.println();
            }
            System.out.println("---");
        }
    }
}
