import java.util.Scanner;

public class Task1_AnagramChecker {

    // Sorts characters of a string using bubble sort
    static char[] sortCharacters(char[] characters) {
        int length = characters.length;
        for (int outer = 0; outer < length - 1; outer++) {
            for (int inner = 0; inner < length - outer - 1; inner++) {
                if (characters[inner] > characters[inner + 1]) {
                    char temp = characters[inner];
                    characters[inner] = characters[inner + 1];
                    characters[inner + 1] = temp;
                }
            }
        }
        return characters;
    }

    // Checks whether two strings are anagrams of each other
    static boolean checkAnagram(String firstWord, String secondWord) {
        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        char[] firstSorted = sortCharacters(firstWord.toLowerCase().toCharArray());
        char[] secondSorted = sortCharacters(secondWord.toLowerCase().toCharArray());

        for (int index = 0; index < firstSorted.length; index++) {
            if (firstSorted[index] != secondSorted[index]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String firstWord = scanner.nextLine().trim();

        System.out.print("Enter second word: ");
        String secondWord = scanner.nextLine().trim();

        if (checkAnagram(firstWord, secondWord)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

        scanner.close();
    }
}