abstract class A {
    public abstract void show();
    public abstract void config();
}
public class AnonymousInnerClassandAbstractClass {
    public static void main(String[] args) {
        A obj = new A() {
            public void show() {
                System.out.println("In Anonymous Class show");
            }
            public void config() {
                System.out.println("In Anonymous Class config");
            }
        };
        obj.config();
        obj.show();

    }
}
