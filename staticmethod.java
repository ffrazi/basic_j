class Mobile {
    //static String type = "Smart Device";   // static variable
    String brand;
    int price;
    String name;

    // ✅ instance method
    void show() {
        System.out.println(brand + " | " + price + " | " + name);
    }

    // ✅ static method (takes object as parameter)
    public static void show1(Mobile m) {
        System.out.println(m.brand + " | " + m.price + " | " + m.name);
    }
}

public class staticmethod{
    public static void main(String[] args) {

        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        obj1.name = "iPhone";

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.price = 1700;
        obj2.name = "Galaxy";

        // instance method calls
        obj1.show();
        obj2.show();

        // static method call with object passed
        Mobile.show1(obj1);
        Mobile.show1(obj2);
    }
}
