public class recursion_ {
    public static int fun(int i, int n) {
        int sum = 0;
        if (i > n) {
            return 0;
        }
        // System.out.print(" " + i);
        fun(i + 1, n);
        // System.out.println();
        sum = sum + i;
        System.out.println(sum);

    }

    public static void main(String[] args) {
        int n = 9;
        fun(1, n);
    }
}
