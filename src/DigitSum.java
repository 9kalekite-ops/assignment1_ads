public class DigitSum {
    static int sum(int n) {
        if (n < 0) return sum(-n);
        if (n / 10 == 0) return n;
        return n % 10 + sum(n / 10);
    }

    public static void main(String[] args) {
        int[] testValues = {0, 5, 123, 9999, 12345, -456, 1000};
        System.out.println("Testing sum(n):");
        for (int k = 0; k < testValues.length; k++) {
            int n = testValues[k];
            System.out.println("sum(" + n + ") = " + sum(n));
        }
    }
}