public class ReverseString {
    static String reverse(String s) {
        if (s.length() <= 1) return s;
        return s.charAt(s.length() - 1) + reverse(s.substring(0, s.length() - 1));
    }

    public static void main(String[] args) {
        String[] testValues = {"a", "Java", "12345"};
        System.out.println("Testing reverse(s):");
        for (int k = 0; k < testValues.length; k++) {
            String s = testValues[k];
            System.out.println("reverse(\"" + s + "\") = \"" + reverse(s) + "\"");
        }
    }
}