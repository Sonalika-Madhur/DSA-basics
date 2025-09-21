//import java.util.Scanner;

public class Extraction {

    public static int Extraction1(int n) {
        int original = n; // keep a copy of the original number
        int revNum = 0;

        while (n > 0) {
            int lastdigit = n % 10; // get last digit
            n = n / 10; // remove last digit
            revNum = (revNum * 10) + lastdigit; // build reversed number
        }

        if (original == revNum) {
            System.out.println(original + " is a palindrome");
        } else {
            System.out.println(original + " is not a palindrome");
        }

        return revNum; // return reversed number
    }

    public static void main(String[] args) {
        Extraction1(1331); // palindrome
        Extraction1(8943); // not palindrome
    }
}
