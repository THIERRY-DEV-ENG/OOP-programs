package Programs;
/*
public class CountWords {
    public static int countWords(String sentence, boolean ignoreCase, String excludeWord) {
        if (sentence == null || sentence.trim().isEmpty()) return 0;
        String[] words = sentence.trim().split("\\s+");
        int count = 0;
        for (String word : words) {
            if (ignoreCase) {
                if (!word.equalsIgnoreCase(excludeWord)) count++;
            } else {
                if (!word.equals(excludeWord)) count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countWords("hello world hello", true, "hello")); // Output: 1
    }
}
 */

import java.util.Scanner;

public class CountWords {
    public static int countWords(String sentence, boolean ignoreCase, String excludeWord) {
        if (sentence == null || sentence.trim().isEmpty()) return 0;
        String[] words = sentence.trim().split("\\s+");
        int count = 0;
        for (String word : words) {
            if (ignoreCase) {
                if (!word.equalsIgnoreCase(excludeWord)) count++;
            } else {
                if (!word.equals(excludeWord)) count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence = scanner.nextLine();
        System.out.print("Enter word to exclude: ");
        String excludeWord = scanner.nextLine();
        boolean ignoreCase;
        while (true) {
            System.out.print("Ignore case? (true/false): ");
            if (scanner.hasNextBoolean()) {
                ignoreCase = scanner.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input. Please enter true or false.");
                scanner.next();
            }
        }
        System.out.println("Word count: " + countWords(sentence, ignoreCase, excludeWord));
    }
}
