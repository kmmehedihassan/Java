package Week8;

public class threeDimAgain {
    public static void main(String[] args) {
        int[][][] arr = new int[2][3][4];

        int count = 1;
        for (int i = 0; i < arr.length; i++) { // floor 
            for (int j = 0; j < arr[i].length; j++) { // rooms
                for (int k = 0; k < arr[i][j].length; k++) { //seats
                    arr[i][j][k] = count++;
                }
            }
        }
        for(int i = 0; i < arr.length; i++) { 
            System.out.println( "Floor " + i + ":");
            for(int j = 0; j < arr[i].length; j++) {
                for(int k = 0; k < arr[i][j].length; k++) {
                    System.out.print(arr[i][j][k] + " "); // floor room seat
                }
                System.out.println();
            }
            System.out.println();
        }
        int totalSum = 0; 
        for(int[][] floor : arr) {
            for(int[] room : floor) {
                for(int seat : room) {
                    totalSum += seat;
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
