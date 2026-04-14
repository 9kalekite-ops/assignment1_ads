import java.math.BigInteger;
import java.util.Scanner;
public class BigFactorial {
    static BigInteger factorial(int n) {
        if (n == 0 || n == 1) return BigInteger.ONE;
        return BigInteger.valueOf(n).multiply(factorial(n - 1));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            BigInteger result = factorial(n);
            System.out.println(n + "! = " + result);
        }
        scanner.close();
    }
}
