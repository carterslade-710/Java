public class stringmethods {
    public static int countWords(String text) {
        if (text == null || text.trim().isEmpty()) return 0;
        return text.trim().split("\\s+").length;
    }

    public static String reverseWithBuilder(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    public static String reverseWithConcat(String text) {
        String rev = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            rev += text.charAt(i);
        }
        return rev;
    }

    public static void main(String[] args) {
        String input = "Java String handling is fast";
        String cleaned = input.trim().replaceAll("\\s+", " ").toLowerCase();

        System.out.println("Cleaned: " + cleaned);
        System.out.println("Length: " + cleaned.length());
        System.out.println("Contains 'java': " + cleaned.contains("java"));
        System.out.println("Words: " + countWords(input));
        System.out.println("Reversed: " + reverseWithBuilder(cleaned));
    }
}