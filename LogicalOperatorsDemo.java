class LogicalOperatorsDemo {
    public static void main(String args[]) {

        // ----------- Logical AND (&&) -----------
        boolean a = true;
        boolean b = false;

        System.out.println("=== Logical AND (&&) ===");
        System.out.println("true && true  = " + (true && true));
        System.out.println("true && false = " + (true && false));
        System.out.println("a && b        = " + (a && b));


        // ----------- Logical OR (||) -----------
        boolean x = true;
        boolean y = false;

        System.out.println("\n=== Logical OR (||) ===");
        System.out.println("true || false = " + (true || false));
        System.out.println("false || false = " + (false || false));
        System.out.println("x || y         = " + (x || y));


        // ----------- Logical NOT (!) -----------
        boolean flag = true;

        System.out.println("\n=== Logical NOT (!) ===");
        System.out.println("!true = " + (!true));
        System.out.println("!false = " + (!false));
        System.out.println("!flag = " + (!flag));


        // ----------- Combined Logical Expressions -----------
        int age = 20;
        int marks = 85;

        System.out.println("\n=== Combined Logical Conditions ===");
        System.out.println("age > 18 && marks > 80  : " + (age > 18 && marks > 80));
        System.out.println("age < 18 || marks > 80  : " + (age < 18 || marks > 80));
        System.out.println("!(marks == 85)          : " + (!(marks == 85)));
    }
}
