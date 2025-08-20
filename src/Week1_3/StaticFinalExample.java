package Week1_3;

public class StaticFinalExample {
    static final double TAX_RATE = 0.13; // Global constant

    public static void main(String[] args) {
        System.out.println("Tax Rate: " + TAX_RATE);

        // TAX_RATE = 0.15; // Uncommenting this line will cause a compile-time error
    }
}
