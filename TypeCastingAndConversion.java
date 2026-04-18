class TypeCastingAndConversion {
    public static void main(String args[]) {

        int a = 257;
        byte k = (byte) a;   // Explicit casting (int → byte)

        float f = 5.6f;
        int t = (int) f;     // Explicit casting (float → int)

        System.out.println("Value of k (byte): " + k);
        System.out.println("Value of t (int): " + t);
    }
}
