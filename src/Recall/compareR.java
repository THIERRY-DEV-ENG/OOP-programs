package Recall;

public class compareR {

        public static int compareReversals(int a, int b, boolean display) {
            int revA = reverse(a);
            int revB = reverse(b);
            if (display) {
                System.out.println("Reversed " + a + ": " + revA);
                System.out.println("Reversed " + b + ": " + revB);
            }
            return Math.max(revA, revB);
        }

        private static int reverse(int num) {
            int reversed = 0;
            num = Math.abs(num);
            while (num > 0) {
                reversed = reversed * 10 + num % 10;
                num /= 10;
            }
            return reversed;
        }

        public static void main(String[] args) {
            System.out.println(compareReversals(123, 456, true)); // Output: Reversed 123: 321\nReversed 456: 654\n654
        }
    }

