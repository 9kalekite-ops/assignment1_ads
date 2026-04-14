public class SumSeries {
    static double sum1(int i) {
        if (i == 1) return 1.0;
        return 1.0 / i + sum1(i - 1);
    }

    static double sum2(int i) {
        if (i == 1) return 1.0 / 3.0;
        return (double) i / (2 * i + 1) + sum2(i - 1);
    }

    static double sum3(int i) {
        if (i == 1) return 1.0 / 2.0;
        return (double) i / (i + 1) + sum3(i - 1);
    }

    public static void main(String[] args) {
        int[] testValues = {1, 2, 3, 4, 5, 10};
        System.out.println("Testing sum1(i) = 1/1 + 1/2 + 1/3 + ... + 1/i");
        for (int k = 0; k < testValues.length; k++) {
            int i = testValues[k];
            System.out.printf("sum1(%2d) = %.6f%n", i, sum1(i));
        }
        System.out.println();
        System.out.println("Testing sum2(i) = 1/3 + 2/5 + 3/7 + ... + i/(2i+1)");
        for (int k = 0; k < testValues.length; k++) {
            int i = testValues[k];
            System.out.printf("sum2(%2d) = %.6f%n", i, sum2(i));
        }
        System.out.println();
        System.out.println("Testing sum3(i) = 1/2 + 2/3 + 3/4 + ... + i/(i+1)");
        for (int k = 0; k < testValues.length; k++) {
            int i = testValues[k];
            System.out.printf("sum3(%2d) = %.6f%n", i, sum3(i));
        }
    }
}