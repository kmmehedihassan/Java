package SearchingAndSorting;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = { 40, 30, 20, 25, 10 };
        System.out.println("Before sorting:");
        printArray(arr);
        selectionSort(arr);
        System.out.println("After sorting:");
        printArray(arr);    
    }
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i; // 0 (40)
            for (int j = i + 1; j < n; j++) { 
                
                if (arr[j] < arr[minIndex]) { //30 < 40
                    minIndex = j; // 30
                }
            }
            int temp = arr[minIndex]; // 30
            arr[minIndex] = arr[i]; // 30 = 40
            arr[i] = temp;//40 = 30
        }
    }
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
