
import java.util.Scanner;

public class TextNormalizerValidator {

    public static String processText(String input) {

        
        String cleaned = input.trim();

        
        cleaned = cleaned.strip();

        
        if (cleaned.isEmpty()) {
            return "EMPTY STRING";
        }

        
        if (cleaned.equalsIgnoreCase("admin")) {
            return "RESERVED WORD";
        }

        
        String result = cleaned.replace("_", " ");

        
        String lower = result.toLowerCase();

        if (lower.startsWith("temp") && lower.endsWith("user")) {
            result = result.concat("_FLAGGED");
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        String result = processText(input);

        System.out.println("Final Result: " + result);

        sc.close();
    }
}