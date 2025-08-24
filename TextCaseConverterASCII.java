import java.util.Scanner;

public class TextCaseConverterASCII {

    public static String convertToUpper(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 97 && ch <= 122) { // lowercase a-z
                sb.append((char)(ch - 32));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static String convertToLower(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 65 && ch <= 90) { // uppercase A-Z
                sb.append((char)(ch + 32));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static String convertToTitle(String text) {
        StringBuilder sb = new StringBuilder();
        boolean newWord = true;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 32) { // space
                sb.append(ch);
                newWord = true;
            } else {
                if (newWord && ch >= 97 && ch <= 122) { 
                    sb.append((char)(ch - 32)); // lowercase → uppercase
                    newWord = false;
                } else if (!newWord && ch >= 65 && ch <= 90) {
                    sb.append((char)(ch + 32)); // uppercase → lowercase
                } else {
                    sb.append(ch);
                }
                newWord = false;
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the text: ");
        String text = sc.nextLine();

        String manualUpper = convertToUpper(text);
        String manualLower = convertToLower(text);
        String manualTitle = convertToTitle(text);

        System.out.println("Manual Uppercase: " + manualUpper);
        System.out.println("Built-in Uppercase: " + text.toUpperCase());

        System.out.println("Manual Lowercase: " + manualLower);
        System.out.println("Built-in Lowercase: " + text.toLowerCase());
        System.out.println("Manual Title Case: " + manualTitle);
        sc.close();
    }
}
