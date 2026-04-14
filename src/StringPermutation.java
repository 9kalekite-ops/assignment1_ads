public class StringPermutation {
    public static void printPermutations(String s) {
        permute("", s);
    }

    private static void permute(String prefix, String remaining) {
        if (remaining.length() == 0) {
            System.out.println(prefix);
            return;
        }
        for (int i = 0; i < remaining.length(); i++) {
            char current = remaining.charAt(i);
            String newPrefix = prefix + current;
            String newRemaining =
                    remaining.substring(0, i) + remaining.substring(i + 1);
            permute(newPrefix, newRemaining);
        }
    }

    public static void main(String[] args) {
        String test = "xyz";
        printPermutations(test);
    }
}