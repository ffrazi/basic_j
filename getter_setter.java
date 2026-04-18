class Human {

    // private data (encapsulation)
    private int age;
    private String name;

    // setter methods
    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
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

public class getter_setter {
    public static void main(String[] args) {

        Human obj = new Human();

        // setting values using setters
        obj.setAge(11);
        obj.setName("Navin");

        // getting values using getters
        System.out.println(obj.getName() + " : " + obj.getAge());
    }
}
