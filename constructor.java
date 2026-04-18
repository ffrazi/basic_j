class Human {

    // private variables (encapsulation)
    private int age;
    private String name;

    // constructor
    public Human(int age, String name) {
        this.age = age;
        this.name = name;
    }

    // getter methods
    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}

public class constructor {
    public static void main(String[] args) {

        // object creation + initialization via constructor
        Human obj = new Human(11, "Navin");

        // access via getters
        System.out.println(obj.getName() + " : " + obj.getAge());
    }
}
