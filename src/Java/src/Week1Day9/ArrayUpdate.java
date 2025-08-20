package Week1Day9;

public class ArrayUpdate {
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5};
        numbers[0] = 7;
        numbers[1] = numbers[2] * numbers[3];

        System.out.print("Array Elements : ");
        for(int i=0; i<numbers.length; i++){
            System.out.print(numbers[i]*2 + " ");
        }
    }
}
