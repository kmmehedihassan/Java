package Week1Day8;

public class StringMethod {
    public static void main(String[] args) {
        String str1 = "hello";
        String str2 = "HELLO";

        System.out.println("String Methods");
        System.out.println("Are 'hello' and 'Hello' equal?" +str1.equals("hello"));
        System.out.println("Are 'hello' and 'HELLO' equal?" +str1.equals("HELLO"));
        System.out.println("Are 'hello' and 'HELLO' equal?" +str1.equalsIgnoreCase(str2));
        System.out.println("First character of 'hello' : " +str1.charAt(0));
        System.out.println("Last character of 'hello': " +str1.charAt(str1.length()-1));

    }
}
