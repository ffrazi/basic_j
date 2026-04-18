class RelationalOperatorsDemo {
    public static void main(String args[]) {

        // ----------- Integer Comparisons -----------
        int a = 10, b = 20;
        System.out.println("=== Integer Comparisons ===");
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));


        // ----------- Float Comparisons -----------
        float x = 5.5f, y = 5.5f;
        System.out.println("\n=== Float Comparisons ===");
        System.out.println("x == y : " + (x == y));
        System.out.println("x != y : " + (x != y));
        System.out.println("x > y  : " + (x > y));
        System.out.println("x < y  : " + (x < y));
        System.out.println("x >= y : " + (x >= y));
        System.out.println("x <= y : " + (x <= y));


        // ----------- Character Comparisons -----------
        char c1 = 'A', c2 = 'B';
        System.out.println("\n=== Character Comparisons ===");
        System.out.println("c1 == c2 : " + (c1 == c2));
        System.out.println("c1 != c2 : " + (c1 != c2));
        System.out.println("c1 > c2  : " + (c1 > c2));
        System.out.println("c1 < c2  : " + (c1 < c2));
        System.out.println("c1 >= c2 : " + (c1 >= c2));
        System.out.println("c1 <= c2 : " + (c1 <= c2));


        // ----------- Boolean Comparisons -----------
        boolean flag1 = true, flag2 = false;
        System.out.println("\n=== Boolean Comparisons ===");
        System.out.println("flag1 == flag2 : " + (flag1 == flag2));
        System.out.println("flag1 != flag2 : " + (flag1 != flag2));
        // > < >= <= NOT allowed for booleans

    }
}
