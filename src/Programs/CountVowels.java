package Programs;
/*
public class CountVowels {
    public static int countVowels(String text, char[] includeExtra, boolean caseSensitive) {
        if (text == null) return 0;
        String vowels = "aeiou";
        for (char c : includeExtra) {
            vowels += c;
        }
        int count = 0;
        for (char c : (caseSensitive ? text : text.toLowerCase()).toCharArray()) {
            if (vowels.indexOf(caseSensitive ? c : Character.toLowerCase(c)) != -1) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countVowels("hello", new char[]{'y'}, false)); // Output: 2
    }
}
 */

import java.util.Scanner;

public class CountVowels {
    public static int countVowels(String text, char[] includeExtra, boolean caseSensitive) {
        if (text == null) return 0;
        String vowels = "aeiou";
        for (char c : includeExtra) {
            vowels += c;
        }
        int count = 0;
        for (char c : (caseSensitive ? text : text.toLowerCase()).toCharArray()) {
            if (vowels.indexOf(caseSensitive ? c : Character.toLowerCase(c)) != -1) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();
        System.out.print("Enter extra characters (e.g., y,æ,p): ");
        String extraInput = scanner.nextLine();
        char[] includeExtra = extraInput.isEmpty() ? new char[0] : extraInput.toCharArray();
        boolean caseSensitive;
        while (true) {
            System.out.print("Case sensitive? (true/false): ");
            if (scanner.hasNextBoolean()) {
                caseSensitive = scanner.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input. Please enter true or false.");
                scanner.next();
            }
        }
        System.out.println("Vowel count: " + countVowels(text, includeExtra, caseSensitive));
    }
}
