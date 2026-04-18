// abstract parent class
abstract class Car
{
    // abstract method (no body)
    public abstract void drive();
    public abstract void fly();

    // concrete method
    public void playMusic()
    {
        System.out.println("Playing music...");
    }
}

// abstract child class
abstract class WagonR extends Car
{
    // providing implementation for abstract method
    public void drive()
    {
        System.out.println("Driving WagonR...");
    }
}

// concrete class
class UpdatedWagonR extends WagonR
{
    public void fly()
    {
        System.out.println("Flying WagonR...");
    }
}

public class AbstractKeyword
{
    public static void main(String[] args)
    {
        // reference of abstract class, object of concrete class
        Car obj = new UpdatedWagonR();

        obj.drive();
        obj.playMusic();

        // downcasting to access child method
        //UpdatedWagonR car = (UpdatedWagonR) obj;
        obj.fly();
    }
}
