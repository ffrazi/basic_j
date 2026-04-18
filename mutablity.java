public class mutablity {
    public static void main(String[] args) {
        String name = "Alice";
        name = name + " Smith"; // Creates a new String object
        System.out.println("Immutable String: " + name);

        String s1 = "Hello";
        String s2 = "Hello";
        System.out.println("s1 and s2 refer to the same object: " + (s1 == s2));
    }
}
