package Week1Day9;

import java.util.*;

public class ReverseArray {
    public static void reverse(int[] arr) {
        int left = 0, right = arr.length-1; 
        while(left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = arr[left];

            left++;
            right--;
        }
    }
    public static void main(String[] args) {
        int[] myArray = {1,2,3,4,5};
        System.out.println("Original Array :" +Arrays.toString(myArray));

        reverse(myArray);

        System.out.println("Reversed Arrays :"+Arrays.toString(myArray));
    }
}
