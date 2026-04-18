import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

// ---------- CUSTOM ANNOTATION ----------
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Info
{
    String author();
    int version();
}

// ---------- SUPER CLASS ----------
class A
{
    public void show()
    {
        System.out.println("in A show");
    }
}

// ---------- CHILD CLASS USING @Override ----------
class B extends A
{
    @Override
    public void show()
    {
        System.out.println("in B show");
    }
}

// ---------- DEPRECATED CLASS ----------
class OldClass
{
    @Deprecated
    public void display()
    {
        System.out.println("Deprecated method");
    }
}

// ---------- CLASS USING CUSTOM ANNOTATION ----------
@Info(author = "Aneesa", version = 1)
class Demo
{
    public void show()
    {
        System.out.println("Hello from Demo class");
    }
}

// ---------- MAIN CLASS ----------
public class AnnotationDemo
{
    @SuppressWarnings("deprecation")
    public static void main(String[] args)
    {
        // Override example
        A obj = new B();
        obj.show();

        // Deprecated example
        OldClass old = new OldClass();
        old.display();

        // Custom annotation reflection
        Demo d = new Demo();
        Class c = d.getClass();

        Info info = (Info) c.getAnnotation(Info.class);

        System.out.println("Author: " + info.author());
        System.out.println("Version: " + info.version());
    }
}
