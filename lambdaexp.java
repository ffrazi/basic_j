// Functional Interface
@FunctionalInterface
interface A
{
    int add(int i, int j);
}

// Another Functional Interface (no return)
@FunctionalInterface
interface B
{
    void show();
}

public class lambdaexp
{
    public static void main(String[] args)
    {
        // -------- Lambda WITHOUT return --------
        B obj1 = () -> System.out.println("Hello from lambda without return");
        obj1.show();

        // -------- Lambda WITH return --------
        A obj2 = (i, j) -> i + j;
        int result = obj2.add(5, 7);
        System.out.println("Result: " + result);

        // -------- Lambda WITH explicit return --------
        A obj3 = (i, j) ->
        {
            return i + j;
        };
        System.out.println("Result 2: " + obj3.add(10, 20));
    }
}
