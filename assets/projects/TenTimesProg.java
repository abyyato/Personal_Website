//@AUTHOR Balla, Aldrine Benedict B.
import java.util.Scanner;

public class TenTimesProg{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int Wordcount = 0;
        int maxWords = 10;
        String TheforbiddenWord = "love";

        System.out.println("Enter a word: ");

        while (Wordcount < maxWords) {
            String userInput = scanner.nextLine();
            Wordcount++;

            if (userInput.equals(TheforbiddenWord)) {
                System.out.println("You have entered the forbidden word, program is now terminated");
                break;
            }

            System.out.println("Word number " + Wordcount + ": " + userInput);

            if (Wordcount < maxWords) {
                System.out.println("Enter another word: ");
            }
        }

        if (Wordcount == maxWords) {
            System.out.println("You have entered " + maxWords + " words. Program ending.");
        }

        scanner.close();
    }
}
