// stringbulider and stringbuffer have the sa,me methods and functionality but 
// stringbuffer is synchronized and thread-safe whereas stringbuilder is not thread-safe

public class stringbuffer {
    public static void main(String[] args) {

        // Empty StringBuffer
        StringBuffer ab = new StringBuffer();
        System.out.println("Capacity of ab: " + ab.capacity());

        // StringBuffer with initial value
        StringBuffer sb = new StringBuffer("Hello");
        System.out.println("Capacity of sb: " + sb.capacity());


        // length
        System.out.println("Length: " + sb.length());

        // delete character at index 2
        sb.deleteCharAt(2);   // removes 'l'
        System.out.println("After deleteCharAt: " + sb);

        // insert character/string
        sb.insert(2, 'l');
        System.out.println("After insert: " + sb);

        // append
        sb.append(" World");
        System.out.println("Mutable StringBuffer: " + sb);
    }
}
