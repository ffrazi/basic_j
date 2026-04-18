class TypePromotion {
    public static void main(String args[]) {

        byte a = 10;
        byte b = 30;

        // During arithmetic operations, byte → int (type promotion)
        int result = a * b;

        System.out.println(result);
    }
}
