public class arrays
{
    public static void main(String[] args)
    {
        // 1️⃣ Array declaration + initialization (static way)
        int[] nums1 = {3, 7, 2, 4};

        // modify element
        nums1[1] = 6;

        // print one element
        System.out.println(nums1[1]);   // 6


        // 2️⃣ Array declaration + creation (runtime / "dynamic" way)
        int[] nums2 = new int[4];

        nums2[0] = 4;
        nums2[1] = 8;
        nums2[2] = 3;
        nums2[3] = 9;

        // print all elements using loop
        for (int i = 0; i < nums2.length; i++)
        {
            System.out.println(nums2[i]);
        }
    }
}
