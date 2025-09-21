public class recurtion3 {
    static void fun(int i, int cout) {
        if (i > cout) {

            return;

        }
        System.out.println(i);

        fun(i + 1, cout);

    }

    public static void main(String[] args) {
        int n = 9;
        fun(1, n);
        System.out.println();
    }

}
