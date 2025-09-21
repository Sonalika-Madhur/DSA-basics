package Array;

import java.util.Arrays;
import java.util.Scanner;

public class basic {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // q. store a roll number
        int a = 19;
        String name = "kunal kushwaha";

        // store 5 roll numbers
        int[] rnos = new int[5];

        // direct initialization
        int[] rnos1 = { 23, 12, 45, 32, 15 };

        // input values for rnos
        for (int i = 0; i < rnos.length; i++) {
            rnos[i] = in.nextInt();
        }

        // print rnos array
        System.out.println(Arrays.toString(rnos));

        // enhanced for loop for rnos1
        for (int num : rnos1) {
            System.out.print(num + " ");
        }

        System.out.println();
        System.out.println(Arrays.toString(rnos1));

        // in.close(); // good practice to close scanner
        String[] str = new String[5];
        for (int i = 0; i < str.length; i++) {
            str[i] = in.next();

        }

        System.out.println(Arrays.toString(str));
        // modify
        str[1] = "Sonalika";
        System.out.println(Arrays.toString(str));
    }
}
