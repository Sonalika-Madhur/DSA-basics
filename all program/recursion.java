public class recursion {

    public static void fun(int counter) {

        if (counter == 3) {
            return;

        }
        System.out.println(counter);
        fun(counter + 1);

    }

    public static void main(String[] args) {
        fun(0);
    }
}