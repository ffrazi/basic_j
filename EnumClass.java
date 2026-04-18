enum Laptop
{
    Macbook(2000), XPS(), Surface(1800), ThinkPad(1700);

    private int price;

    private Laptop(){
        price=500;
    }

    // constructor (called automatically)
    Laptop(int price)
    {
        this.price = price;
    }

    // getter
    public int getPrice()
    {
        return price;
    }

    // setter
    public void setPrice(int price)
    {
        this.price = price;
    }
}

public class EnumClass
{
    public static void main(String[] args)
    {
        for (Laptop lap : Laptop.values())
        {
            System.out.println(lap + " : " + lap.getPrice());
        }
    }
}
