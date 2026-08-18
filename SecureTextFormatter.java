
import java.util.Scanner;

public class SecureTextFormatter {

    // Convert full name to Title Case
    public static String titleCase(String name) {

        String[] words = name.trim().toLowerCase().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {

            String formattedWord =
                    word.substring(0, 1).toUpperCase()
                    + word.substring(1);

            result.append(formattedWord).append(" ");
        }

        return result.toString().trim();
    }

    // Mask email
    public static String maskEmail(String email) {

        email = email.trim();

        int atIndex = email.indexOf("@");

        if (atIndex == -1) {
            return "Invalid Email";
        }

        String username = email.substring(0, atIndex);
        String domain = email.substring(atIndex);

        if (username.length() <= 3) {
            return username + "*****" + domain;
        }

        String visiblePart = username.substring(0, 3);
        String maskedPart = "*".repeat(username.length() - 3);

        return visiblePart + maskedPart + domain;
    }

    // Reverse each word individually
    public static String reverseWords(String sentence) {

        String[] words = sentence.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {

            StringBuilder reversed = new StringBuilder(word)
                    .reverse();

            result.append(reversed).append(" ");
        }

        return result.toString().trim();
    }

    // Count vowels
    public static int countVowels(String sentence) {

        int count = 0;

        char[] chars = sentence.toLowerCase().toCharArray();

        for (char ch : chars) {
            if (ch == 'a' || ch == 'e' ||
                ch == 'i' || ch == 'o' ||
                ch == 'u') {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter full name: ");
        String fullName = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();

        // isBlank()
        if (fullName.isBlank()) {
            System.out.println("Name cannot be blank.");
            sc.close();
            return;
        }

        String formattedName = titleCase(fullName);

        String cleanedEmail = email.trim();

        // Email validation using regex
        boolean validEmail = cleanedEmail.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );

        String maskedEmail = maskEmail(cleanedEmail);

        String reversedSentence = reverseWords(sentence);

        int vowelCount = countVowels(sentence);

        // Demonstrate == versus equals()
        String s1 = "Java";
        String s2 = new String("Java");

        System.out.println("\n----- Secure Text Report -----");
        System.out.println("Formatted Name : " + formattedName);
        System.out.println("Masked Email : " + maskedEmail);
        System.out.println("Valid Email : " + validEmail);
        System.out.println("Reversed Words : " + reversedSentence);
        System.out.println("Vowel Count : " + vowelCount);

        System.out.println("\nString Comparison:");
        System.out.println("Using == : " + (s1 == s2));
        System.out.println("Using equals() : " + s1.equals(s2));

        sc.close();
    }
}