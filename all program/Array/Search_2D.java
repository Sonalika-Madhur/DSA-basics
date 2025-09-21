package Array;

import java.util.Arrays;
import java.util.Scanner;

//import javax.sound.sampled.SourceDataLine;

public class Search_2D {

    public static boolean searchMatrix(int[][] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == target) {
                    System.out.println("found at row " + i + " col " + j);
                    return true;
                }

            }

        }
        System.out.println("Not found");
        return false;

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[][] arr = new int[3][3];
        System.out.println("Enter the matrix");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = in.nextInt();

                // System.out.print(arr[i][j] + " ");

            }
            // System.out.println();

        }
        // printing matrix using for-each loop
        System.out.println("Matrix is :");
        for (int[] row : arr) {
            for (int element : row) {
                System.out.print(element + " ");
            }
            System.out.println();
        }

        System.out.println("Enter target to Search: ");
        int target = in.nextInt();
        searchMatrix(arr, target);

    }
}