class Human {

    // private data (encapsulation)
    private int age = 11;
    private String name = "whatever";

    // getter methods
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}

public class encapsulation{
    public static void main(String[] args) {

        Human obj = new Human();

        // getting values using getters
        System.out.println(obj.getName() + " : " + obj.getAge());
    }
}
