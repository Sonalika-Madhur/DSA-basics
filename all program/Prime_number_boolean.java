public class Prime_number_boolean {
    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;
        for (int i = 2; i * i <= n; i++) {
            // System.out.println(" " + n);
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int number = 2;
        int N = 10;
        for (int i = 1; i < N; i++) {
            if (isPrime(number)) {

                System.out.println(number + " is prime");
            }
            number++; // else {
            // System.out.println(n + " is not prime number ");
            // }
        }
        // TC --> root 2

    }

}
