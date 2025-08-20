package StringMethodsAndExceptions;

public class StringMethods {
    public static void main(String[] args) {
        String s = "Hello, Person.   ";

        // Convert to lower case
        String lower = s.toLowerCase();
        System.out.println("Lowercase: " + lower);

        // Convert to upper case
        String upper = s.toUpperCase();
        System.out.println("Uppercase: " + upper);

        // Trim spaces
        String trimmed = s.trim();
        System.out.println("Trimmed: [" + trimmed + "]");

        // Replace characters
        String replaced = s.replace('o', 'a');
        System.out.println("Replaced: " + replaced);

        // Replace first occurrence of a word
        String sentence = "Java course is a programming course";
        String replaceFirst = sentence.replaceFirst("course", "language");
        System.out.println("Replace First: " + replaceFirst);

        // Replace all occurrences of a word
        String replaceAll = sentence.replaceAll("course", "language");
        System.out.println("Replace All: " + replaceAll);

        // Find index of a word
        int index = sentence.indexOf("programming");
        System.out.println("Index of 'programming': " + index);

        // Extract substring
        String substring = sentence.substring(5, 14);
        System.out.println("Substring (5,14): " + substring);

        // Split example
        String email = "user@example.com";
        String[] parts = email.split("@");
        System.out.println("Email Username: " + parts[0]);
        System.out.println("Email Domain: " + parts[1]);
    }
}
