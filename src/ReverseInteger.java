public class ReverseInteger {
    static void printReversal(int n) {
        if (n < 0) {
            System.out.print("-");
            printReversal(-n);
            return;
        }
        System.out.print(n % 10);
        if (n / 10 != 0) {
            printReversal(n / 10);
        }
    }

    public static void main(String[] args) {
        int[] testValues = {5, 98765, -456};
        System.out.println("Testing printReversal(n):");
        for (int k = 0; k < testValues.length; k++) {
            int n = testValues[k];
            System.out.print("printReversal(" + n + ") = ");
            printReversal(n);
            System.out.println();
        }
    }
}