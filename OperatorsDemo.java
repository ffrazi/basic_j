class OperatorsDemo {
    public static void main(String args[]) {

        // ------------------ Arithmetic Operators ------------------
        int a = 10;
        int b = 3;

        System.out.println("=== Arithmetic Operators ===");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));


        // ------------------ Assignment Operators ------------------
        int x = 5;

        System.out.println("\n=== Assignment Operators ===");
        x += 3;   // x = x + 3
        System.out.println("x += 3 → " + x);

        x -= 2;   // x = x - 2
        System.out.println("x -= 2 → " + x);

        x *= 4;   // x = x * 4
        System.out.println("x *= 4 → " + x);

        x /= 3;   // x = x / 3
        System.out.println("x /= 3 → " + x);

        x %= 5;   // x = x % 5
        System.out.println("x %= 5 → " + x);


        // ------------------ Increment / Decrement ------------------

        System.out.println("\n=== Increment & Decrement ===");

        // Postfix Increment (p++)
        int p = 5;
        System.out.println("\nPostfix Increment:");
        System.out.println("p = " + p);
        System.out.println("p++ = " + (p++));  // prints 5 then becomes 6
        System.out.println("After p++ → " + p);

        // Prefix Increment (++q)
        int q = 5;
        System.out.println("\nPrefix Increment:");
        System.out.println("q = " + q);
        System.out.println("++q = " + (++q));  // increments then prints 6
        System.out.println("After ++q → " + q);

        // Postfix Decrement (r--)
        int r = 8;
        System.out.println("\nPostfix Decrement:");
        System.out.println("r = " + r);
        System.out.println("r-- = " + (r--));  // prints 8 then becomes 7
        System.out.println("After r-- → " + r);

        // Prefix Decrement (--s)
        int s = 8;
        System.out.println("\nPrefix Decrement:");
        System.out.println("s = " + s);
        System.out.println("--s = " + (--s));  // becomes 7 then prints 7
        System.out.println("After --s → " + s);
    }
}
