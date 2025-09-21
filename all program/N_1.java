public class N_1 {

    public static void fun(int i, int n) {
        if (i == 0) {
            return;
        }
        System.out.println(i);
        fun(i - 1, n);

    }

    public static void main(String[] args) {
        int n = 9;
        fun(n, n);
    }
}
