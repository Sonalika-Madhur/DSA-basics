public class recursion1 {

    static int counter = 0;

    public static void fun() {
        if (counter == 3) {
            return;
        }
        System.out.println(counter);
        counter++;
        fun();
    }

    public static void main(String[] args) {
        fun();
    }

}
