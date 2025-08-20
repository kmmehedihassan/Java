package SearchingAndSorting;

public class bubbleSort {
    public static void main(String[] args) {
        int[] arr = {40, 30, 20, 25, 10};
        System.out.println("Before sorting:");
        printArray(arr);
        bubbleSort(arr);
        System.out.println("After sorting:");
        printArray(arr);
    }
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) { //number of iteration i=0
            boolean flag = false; //track if any swap occurs in this iteration
            for (int j = 0; j < n - i - 1; j++) { //number of times we are comparing the elements j<4
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j]; //swap
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp; //swapping completed
                    flag = true;
                }
            }
            if(!flag) //if no swap occurs in this iteration then break(array is already sorted)
                break;
        }
    }
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
