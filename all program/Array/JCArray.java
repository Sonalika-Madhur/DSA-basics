package Array;

import java.util.ArrayList;
import java.util.Scanner;

public class JCArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>(10);
        // list.add(67);
        // list.add(68);
        // list.add(69);
        // list.add(70);
        // list.add(63);
        // list.add(672);
        // list.add(676);
        // list.add(63);
        // list.add(67);
        // list.add(54);
        // list.add(67);
        // list.add(67);
        // list.add(67);

        // System.out.println(list);
        // System.out.println(list.contains(453));
        // System.out.println();

        // add
        for (int i = 0; i < 5; i++) {
            list.add(in.nextInt());
        }

        for (int i = 0; i < 5; i++) {
            System.out.print(list.get(i));
        }
        System.out.println(list);
    }

}
