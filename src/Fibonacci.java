public class Fibonacci {
    static int callCount = 0;

    static int fib(int n) {
        callCount++;
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        int[] testValues = {0, 1, 2, 3, 4, 5, 6, 7};
        System.out.println("n\tfib(n)\tCalls");
        for (int i = 0; i < testValues.length; i++) {
            int n = testValues[i];
            callCount = 0;
            int result = fib(n);
            System.out.println(n + "\t" + result + "\t" + callCount);
        }
    }
}
