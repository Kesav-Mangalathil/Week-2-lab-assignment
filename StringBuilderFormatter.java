import java.util.Scanner;

public class StringBuilderFormatter{
    public static String[] extractWords(String text) {
        int spaces = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') spaces++;
        }
        String[] words = new String[spaces + 1];
        int start = 0, index = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                words[index++] = text.substring(start, i);
                start = i + 1;
            }
        }
        words[index] = text.substring(start);
        return words;
    }

    public static String justify(String[] words, int width) {
        String result = "";
        int i = 0, lineNum = 1;
        while (i < words.length) {
            int lineLen = words[i].length();
            int j = i + 1;
            while (j < words.length && lineLen + 1 + words[j].length() <= width) {
                lineLen += 1 + words[j].length();
                j++;
            }

            String line = "";
            int gaps = j - i - 1;
            if (j == words.length || gaps == 0) {
                line = words[i];
                for (int k = i + 1; k < j; k++) line += " " + words[k];
                while (line.length() < width) line += " ";
            } else {
                int totalSpaces = width;
                for (int k = i; k < j; k++) totalSpaces -= words[k].length();
                int evenSpace = totalSpaces / gaps;
                int extra = totalSpaces % gaps;
                line = words[i];
                for (int k = i + 1; k < j; k++) {
                    int spaces = evenSpace + (extra-- > 0 ? 1 : 0);
                    for (int s = 0; s < spaces; s++) line += " ";
                    line += words[k];
                }
            }

            result += lineNum + ". " + line + " (" + line.length() + " chars)\n";
            lineNum++;
            i = j;
        }
        return result;
    }

    public static String centerAlign(String[] words, int width) {
        String result = "";
        int i = 0, lineNum = 1;
        while (i < words.length) {
            String line = words[i];
            int j = i + 1;
            while (j < words.length && line.length() + 1 + words[j].length() <= width) {
                line += " " + words[j];
                j++;
            }
            int padding = width - line.length();
            int leftPad = padding / 2;
            int rightPad = padding - leftPad;

            String leftSpaces = "", rightSpaces = "";
            for (int k = 0; k < leftPad; k++) leftSpaces += " ";
            for (int k = 0; k < rightPad; k++) rightSpaces += " ";

            String finalLine = leftSpaces + line + rightSpaces;
            result += lineNum + ". " + finalLine + " (" + finalLine.length() + " chars)\n";
            lineNum++;
            i = j;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text:");
        String text = sc.nextLine();
        System.out.print("Enter width: ");
        int width = sc.nextInt();

        String[] words = extractWords(text);

        System.out.println("\nJustified:\n" + justify(words, width));
        System.out.println("Center-aligned:\n" + centerAlign(words, width));
    }
}
