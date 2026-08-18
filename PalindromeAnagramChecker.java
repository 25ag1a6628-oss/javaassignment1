
import java.util.Arrays;
import java.util.Scanner;

public class PalindromeAnagramChecker {

    // Remove spaces and punctuation, convert to lowercase
    public static String cleanString(String str) {
        return str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
    }

    // Palindrome check
    public static boolean isPalindrome(String str) {

        String cleaned = cleanString(str);

        String reversed = new StringBuilder(cleaned)
                .reverse()
                .toString();

        return cleaned.equals(reversed);
    }

    // Anagram check
    public static boolean isAnagram(String str1, String str2) {

        String clean1 = cleanString(str1);
        String clean2 = cleanString(str2);

        if (clean1.length() != clean2.length()) {
            return false;
        }

        char[] arr1 = clean1.toCharArray();
        char[] arr2 = clean2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        System.out.print("Enter third string: ");
        String str3 = sc.nextLine();

        boolean palindrome = isPalindrome(str1);
        boolean anagram = isAnagram(str2, str3);

        String cleaned = cleanString(str1);

        // Regex validation
        boolean alphanumeric = cleaned.matches("[a-zA-Z0-9]+");

        // Contains substring
        boolean containsPlan = str1.toLowerCase().contains("plan");

        // String.format()
        String formattedReport = String.format(
                "[ Palindrome : %b | Anagram : %b ]",
                palindrome,
                anagram
        );

        // String.join()
        String finalReport = String.join("\n",
                "Palindrome Check : \"" + str1 + "\" -> " + palindrome,
                "Anagram Check : \"" + str2 + "\" & \"" + str3 + "\" -> " + anagram,
                "Formatted Report : " + formattedReport,
                "Contains 'plan' : " + containsPlan,
                "Alphanumeric after cleaning : " + alphanumeric
        );

        System.out.println("\n" + finalReport);

        // Demonstrate intern() and hashCode()
        String a = new String("Java");
        String b = new String("Java");

        String internedA = a.intern();
        String internedB = b.intern();

        boolean hashCodesEqual =
                internedA.hashCode() == internedB.hashCode();

        System.out.println(
                "HashCodes equal for interned strings : "
                        + hashCodesEqual
        );

        sc.close();
    }
}