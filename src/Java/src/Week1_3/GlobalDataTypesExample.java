package Week1_3;

public class GlobalDataTypesExample {
    static int globalInt = 42;
    static String globalString = "Hello, World!";
    static int[] globalArray = {1, 2, 3};

    public static void main(String[] args) {
        System.out.println("Global Int: " + globalInt);
        System.out.println("Global String: " + globalString);
        System.out.println("Global Array: " + globalArray[0]);
    }
}
