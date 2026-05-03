import java.util.Scanner;

public class AnagramChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String firstWord = scanner.next();

        System.out.print("Enter second word: ");
        String secondWord = scanner.next();

        if (checkAnagram(firstWord, secondWord)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        scanner.close();
    }

    public static boolean checkAnagram(String firstWord, String secondWord) {
        if (firstWord.length() != secondWord.length()) return false;

        char[] firstChars = firstWord.toLowerCase().toCharArray();
        char[] secondChars = secondWord.toLowerCase().toCharArray();

        bubbleSortCharacters(firstChars);
        bubbleSortCharacters(secondChars);

        for (int index = 0; index < firstChars.length; index++) {
            if (firstChars[index] != secondChars[index]) return false;
        }
        return true;
    }

    public static void bubbleSortCharacters(char[] characters) {
        for (int outer = 0; outer < characters.length - 1; outer++) {
            for (int inner = 0; inner < characters.length - outer - 1; inner++) {
                if (characters[inner] > characters[inner + 1]) {
                    char temp = characters[inner];
                    characters[inner] = characters[inner + 1];
                    characters[inner + 1] = temp;
                }
            }
        }
    }
}