package SearchingAndSorting;

public class insertionSort {
    public static void main(String[] args) {
        int[] arr = {40, 30, 20, 25, 10};
        System.out.println("Before sorting:");
        printArray(arr);
        insertionSort(arr);
        System.out.println("After sorting:");
        printArray(arr);
    
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.println(arr[i]);
        // }
    }

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) { //i = 1 unsorted
            int temp = arr[i]; // temp = arr[1] = 30
            int j = i - 1; // arr[0] = 40
            while (j >= 0 && arr[j] > temp) {   //sorted part 40>30
                arr[j + 1] = arr[j];  //arr[0+1] = arr[0] = 40 (40 is moved to the right)
                j--; // -1
            }
            arr[j + 1] = temp; // 40 = temp
        }
    }
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
