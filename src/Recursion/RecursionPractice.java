package Recursion;

public class RecursionPractice {
    public static int sum(int n) { //5 4 3 2 1 0 sum(0) = 0 sum(1) =1 + 0 = 1 sum(2) = 2 + 1 = 3
        if (n == 0) { //base case   // 1+0=1 2+1=3 3+3=6 4+6=10 5+10=15
            return 0;
        }
        return n + sum(n - 1); //return 1 + sum(0)
    }

    public static String reverse(String str) { //hello ello llo lo o
        if (str.length() <= 1) { //base case 
            return str;
        }
        return reverse(str.substring(1)) + str.charAt(0); //h e l l o
        // reverse(lo) reverse(o) + l 
        // reverse(llo) reverse (lo) + l
        // reverse(ello) reverse(llo) + e
    }
    public static int countDigit(int num) { //12345 1234 123 12 1 0
        if (num == 0) { //base case 
            return 0;
        }
        return 1 + countDigit(num / 10); // 1 + countDigit(1234) 1 + countDigit(123) 1 + countDigit(12) 1 + countDigit(1) 1 + countDigit(0)
        // countDigit(0) = 0 countDigit(1) = 1 + 0 = 1 countDigit(12) = 1 + 1 = 2
        // 1000/10 = 100 100/10 = 10 10/10 = 1 1/10 = 0
    }

    public static int power(int base, int e){ //power(2,4) power(2,3) power (2,2)
        if(e == 0){ //base case
            return 1;
        }
        return base * power(base, e-1); // return 2 * power(2,3) //return 2 * power(2,2)
        //power(2,0) = 1
        //power(2,1) = 2 * 1 = 2
        //power(2,2) = 2 * 2 = 4
        //power(2,3) = 2 * 4 = 8
        //power(2,4) = 2 * 8 = 16
    }


public static void main(String[] args) {
    int n = 5;
    System.out.println(sum(n));
    String str = "hello";
    System.out.println(reverse(str));
    int num = 12345;
    System.out.println(countDigit(num));
    int base = 2;
    int e = 4;
    System.out.println(power(base, e));
    
}
}