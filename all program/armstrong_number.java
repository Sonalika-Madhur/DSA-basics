public class armstrong_number {
    public static int Armstrong(int n) {
        int original = n;
        System.out.println(original);
        int sum = 0;
        int digits = String.valueOf(n).length();
        while (n > 0) {
            int lastdigit = n % 10;

            System.out.println(lastdigit + " --> power " + digits);
            sum = sum + (int) Math.pow(lastdigit, digits);
            System.out.println(" current sum " + sum);
            n = n / 10;

        }
        System.out.println("Armstrong Number: " + sum);
        if (sum == original) {
            System.out.println(original + " is an Armstrong number.");
        } else {
            System.out.println(original + " is NOT an Armstrong number.");
        }

        return sum;
    }

    public static void main(String[] args) {
        Armstrong(153);
    }

}
