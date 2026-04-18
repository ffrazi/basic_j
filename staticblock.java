class Mobile {
    static String type;   // static variable (shared)
    String brand;
    int price;
    String name;

    // 🔹 static block (runs ONCE when class is loaded)
    static {
        type = "Smart Device";
        System.out.println("Static block executed");
    }

    void show() {
        System.out.println(type + " | " + brand + " | " + price + " | " + name);
    }
}

public class staticblock {
    public static void main(String[] args) {

        Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1500;
        obj1.name = "iPhone";

        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.price = 1700;
        obj2.name = "Galaxy";

        obj1.show();
        obj2.show();
    }
}
