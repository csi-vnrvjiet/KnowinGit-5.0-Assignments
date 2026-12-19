public class SpaceTrimmer {
    public static String trimSpaces(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        int start = 0;
        int end = input.length() - 1;

        while (start <= end && input.charAt(start) == ' ') {
            start++;
        }

        while (end >= start && input.charAt(end) == ' ') {
            end--;
        }

        if (start > end) {
            return "";
        }

        return input.substring(start, end + 1);
    }
}
