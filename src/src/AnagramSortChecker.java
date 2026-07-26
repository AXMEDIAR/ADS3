import java.util.Scanner;

public class AnagramSortChecker {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String firstWord = inputScanner.nextLine();

        System.out.print("Enter second word: ");
        String secondWord = inputScanner.nextLine();

        System.out.println(areAnagramsBySorting(firstWord, secondWord) ? "YES" : "NO");

        inputScanner.close();
    }

    // Checks whether two words are anagrams by sorting their letters and comparing them
    public static boolean areAnagramsBySorting(String firstWord, String secondWord) {
        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        char[] firstLetters = firstWord.toCharArray();
        char[] secondLetters = secondWord.toCharArray();

        sortLettersAscending(firstLetters);
        sortLettersAscending(secondLetters);

        for (int position = 0; position < firstLetters.length; position++) {
            if (firstLetters[position] != secondLetters[position]) {
                return false;
            }
        }
        return true;
    }

    // Sorts a character array in ascending order (manual bubble sort, no built-in sort methods)
    public static void sortLettersAscending(char[] letters) {
        int lettersCount = letters.length;
        for (int outerPass = 0; outerPass < lettersCount - 1; outerPass++) {
            for (int innerPass = 0; innerPass < lettersCount - 1 - outerPass; innerPass++) {
                if (letters[innerPass] > letters[innerPass + 1]) {
                    char temporaryLetter = letters[innerPass];
                    letters[innerPass] = letters[innerPass + 1];
                    letters[innerPass + 1] = temporaryLetter;
                }
            }
        }
    }
}
