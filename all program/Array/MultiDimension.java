package Array;

//import java.util.Arrays;
import java.util.*;

public class MultiDimension {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] arr1 = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };
        // input
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[i].length; j++) {

                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();

        }
        // input
        int[][] arr = new int[3][3];
        for (int row = 0; row < arr.length; row++) { // row
            for (int col = 0; col < arr[row].length; col++) { // column
                arr[row][col] = sc.nextInt();
                // output
                System.out.print(arr[row][col] + " ");

            }
            System.out.println();

        }

    }
}
