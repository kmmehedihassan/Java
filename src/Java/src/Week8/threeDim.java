package Week8;

public class threeDim {
    public static void main(String[] args) {
        int[][][] arr = new int[1][2][2]; 

        arr[0][0][0] = 1;
        arr[0][0][1] = 2;
        arr[0][1][0] = 4;
        arr[0][1][1] = 5;


        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                for(int k = 0; k < arr[i][j].length; k++) {
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
        }
    }
}
