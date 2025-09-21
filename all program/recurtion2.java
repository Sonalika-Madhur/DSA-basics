public class recurtion2 {
    static void fun(int i, int n) {
        if (i > n) {
            return;

        }
        System.out.println("Raj");
        fun(i + 1, n);
    }

    public static void main(String[] args) {
        int n = 3;
        // System.out.println(n);
        fun(1, n);

    }

}
