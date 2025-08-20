package Week1_3;

public class ScopeExample {
    static int id = 1001; // Global variable

    public static void main(String[] args) {
        int id = 2000; // Local variable shadows global variable
        System.out.println("Local ID: " + id); // Prints 2000
        System.out.println("Global ID: " + ScopeExample.id); // Prints 1001
    }
}
