package Week1_3;

public class FinalExample {
    public static void main(String[] args) {
        // final int num = 10;
        // num = 20; // Compile-time error

        final int[] array = {1, 2, 3};
        array[0] = 10; // Allowed (modifying content)
        // array = new int[]{4, 5, 6}; // Compile-time error (changing reference)
    }
}
