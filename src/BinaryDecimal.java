public class BinaryDecimal {
    public static int bin2dec(String s) {
        if (s.length() == 0) {
            return 0;
        }
        char first = s.charAt(0);
        int digit = first - '0';
        int power = s.length() - 1;
        return digit * (int) Math.pow(2, power) + bin2dec(s.substring(1));
    }

    public static void main(String[] args) {
        String bin1 = "110";
        String bin2 = "1101";
        System.out.println(bin1 + " -> " + bin2dec(bin1));
        System.out.println(bin2 + " -> " + bin2dec(bin2));
    }
}