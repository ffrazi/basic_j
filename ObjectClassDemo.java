class Laptop
{
    String brand;
    int price;

    Laptop(String brand, int price)
    {
        this.brand = brand;
        this.price = price;
    }

    // Overriding hashCode()
    //public int hashCode()
    //{
    //    return price;
    //}
}

public class ObjectClassDemo
{
    public static void main(String[] args)
    {
        Laptop l1 = new Laptop("Dell", 50000);
        Laptop l2 = new Laptop("HP", 60000);

        System.out.println("Hashcode of l1: " + l1);
        System.out.println("Hashcode of l2: " + l2);

        Object obj = l1;   // upcasting to Object
        System.out.println("Hashcode via Object ref: " + obj.hashCode());
    }
}
