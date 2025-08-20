package SearchingAndSorting;

public class mergeSort {
    public static void main(String[] args) {
        int[] arr = {40, 30, 20, 25, 10}; //logn = log(2)5 = 2.32
        System.out.println("Before sorting:");
        printArray(arr);
        mergeSort(arr, 0, arr.length - 1);
        System.out.println("After sorting:");
        printArray(arr);
    }
    //for splitting logn times
    //for merging n times
    public static void mergeSort(int[] arr, int l, int r) {
        if (l < r) { // 40 30 20 25 10 (30  < 40)
            int m = (l + r) / 2;
            mergeSort(arr, l, m); //left
            mergeSort(arr, m + 1, r); //right
            merge(arr, l, m, r); //merge
        }
        
    }
    public static void merge(int[] arr,int l, int m, int r){ //merging
        int n1 = m - l + 1; //40 30
        int n2 = r - m;
        int[] L = new int[n1]; // temporary arrays for sorting
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) {
            L[i] = arr[l + i]; //copying the elements
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[m + 1 + j]; //copying the elements 
        }
        int i = 0, j = 0;
        int k = l; // k is the starting index 0 ; placing the elements back to original array
        while (i < n1 && j < n2) { //merging the elements(40 30 20 25 10)
            if (L[i] <= R[j]) { //comparing temp arrays
                arr[k] = L[i]; //placing the elements back to original array
                i++;
            } else {
                arr[k] = R[j]; //placing the elements back to original array
                j++;
            }
            k++;
        }
        while (i < n1) { //remaining elements check
            arr[k] = L[i]; //putting the elements back to original array
            i++;
            k++;
        }
        while (j < n2) { //Remaining elements check
            arr[k] = R[j]; //putting the elements back to original array
            j++;
            k++;
        }
    }
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
