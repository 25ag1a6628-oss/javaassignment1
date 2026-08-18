
import java.util.Scanner;

public class StringAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        System.out.print("Enter a character to search: ");
        char searchChar = sc.next().charAt(0);

        
        String[] words = sentence.split("\\s+");

      
        int wordCount = words.length;

        
        int firstSpace = sentence.indexOf(" ");
        int lastSpace = sentence.lastIndexOf(" ");

        String firstWord;
        String lastWord;

        if (firstSpace == -1) {
            firstWord = sentence.substring(0);
            lastWord = sentence.substring(0);
        } else {
            firstWord = sentence.substring(0, firstSpace);
            lastWord = sentence.substring(lastSpace + 1);
        }

        
        int firstIndex = sentence.indexOf(searchChar);
        int lastIndex = sentence.lastIndexOf(searchChar);

        
        int comparison = firstWord.compareTo(lastWord);

        
        char[] characters = sentence.toCharArray();

        char firstCharacter = characters[0];
        int asciiValue = (int) firstCharacter;

        
        String asciiString = String.valueOf(asciiValue);

        System.out.println("\n----- Analysis Report -----");
        System.out.println("Word Count : " + wordCount);
        System.out.println("First Word : " + firstWord);
        System.out.println("Last Word : " + lastWord);
        System.out.println("First '" + searchChar + "' index : " + firstIndex);
        System.out.println("Last '" + searchChar + "' index : " + lastIndex);
        System.out.println("Comparison (first vs last word) : " + comparison);
        System.out.println("First Character : " + firstCharacter);
        System.out.println("ASCII Value : " + asciiString);

        sc.close();
    }
}