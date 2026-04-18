import java.util.Scanner;

public class strings {

    public static void main(String[] args) {

        // 1️⃣ String declaration (direct / literal)
        String s1 = "Hello";

        // 2️⃣ String declaration using class (new keyword)
        String s2 = new String("World");

        // 3️⃣ String input using Scanner
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String input = sc.nextLine();

        // 4️⃣ String concatenation using +
        String combined = s1 + " " + s2;

        // 5️⃣ charAt() operation
        char firstChar = input.charAt(0);

        // 6️⃣ Printing everything
        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println("Input = " + input);
        System.out.println("Concatenated = " + combined);
        System.out.println("First character of input = " + firstChar);

        sc.close();
    }
}
