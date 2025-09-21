package Array;

import java.util.Arrays;

public class SetMatrixzeroes {
    public static void main(String[] args) {
        int[][] matrix = {
                { 1, 1, 1 },
                { 1, 0, 1 },
                { 1, 1, 1 }
        };
        System.out.println(Arrays.deepToString(matrix));
        int m = matrix.length;
        int n = matrix[0].length;
        boolean firstCol = false, firstrow = false;
        // Step 1 - check if first column need zero
        for (int j = 0; j < m; j++) {
            if (matrix[j][0] == 0) {
                firstCol = true;

            }
        }
        // Step 2 - check if first row need zero
        for (int i = 0; i < n; i++) {
            if ((matrix[0][i] == 0)) {
                firstrow = true;

            }
        }
        // step 3- use first row and col as markers
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;

                }
            }
        }
        // Step 4: set zeroes using markers
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }
        // Step 5: update first column
        if (firstCol) {
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }

        // Step 6: update first row
        if (firstrow) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }
    }
}
