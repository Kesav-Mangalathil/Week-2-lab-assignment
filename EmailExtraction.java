import java.util.*;

public class EmailExtraction {
    public static boolean isValid(String email) {
        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dot = email.lastIndexOf('.');
        return (at > 0 && at == lastAt && dot > at && dot < email.length() - 1);
    }

    public static void analyze(String email) {
        if (!isValid(email)) {
            System.out.println(email + " -> Invalid");
            return;
        }
        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');
        String username = email.substring(0, at);
        String domain = email.substring(at + 1);
        String domainName = email.substring(at + 1, dot);
        String extension = email.substring(dot + 1);

        System.out.println("Email: " + email);
        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);
        System.out.println("Domain Name: " + domainName);
        System.out.println("Extension: " + extension);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of emails: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String email = sc.nextLine();
            analyze(email);
        }
        sc.close();
    }
}
