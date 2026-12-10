public class Permutations {
    public static void permute(String chosen, String remaining) {
        if (remaining.length() == 0) {
            System.out.println(chosen);
            return;
        }

        for (int i = 0; i < remaining.length(); i++) {
            char ch = remaining.charAt(i);
            String nextRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
            permute(chosen + ch, nextRemaining);
        }
    }

    public static void main(String[] args) {
        permute("", "ABC");
    }
}
