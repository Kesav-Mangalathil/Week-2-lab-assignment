import java.util.*;

public class CaesarCipher {
    static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c >= 'A' && c <= 'Z') {   // uppercase
                result.append((char)((c - 'A' + shift) % 26 + 'A'));
            } else if (c >= 'a' && c <= 'z') {  // lowercase
                result.append((char)((c - 'a' + shift) % 26 + 'a'));
            } else {
                result.append(c); // spaces/punctuation unchanged
            }
        }
        return result.toString();
    }

    static String decrypt(String text, int shift) {
        return encrypt(text, 26 - shift);  // decryption = reverse shift
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter shift: ");
        int shift = sc.nextInt();

        String cipher = encrypt(text, shift);
        System.out.println("Encrypted : " + cipher);

        String original = decrypt(cipher, shift);
        System.out.println("Decrypted : " + original);
    }
}

