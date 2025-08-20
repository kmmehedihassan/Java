package StringMethodsAndExceptions;

public class FindString {
    public static void main(String[] args) {
        System.out.println(FindString("hello World", "l"));
    }

    public static int FindString(String str1, String find){
        int count = 0;
        int index = 0;

        while((index = str1.indexOf(find, index)) != -1){
            count++;
            index += find.length();
        }
        return count;
    }
}
