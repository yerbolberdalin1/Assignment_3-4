import java.util.Scanner;

public class KthSmallestFinder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int arraySize = scanner.nextInt();

        int[] numbers = new int[arraySize];
        System.out.println("Enter " + arraySize + " numbers:");
        for (int index = 0; index < arraySize; index++) {
            numbers[index] = scanner.nextInt();
        }

        System.out.print("Enter k (position of smallest element to find): ");
        int kPosition = scanner.nextInt();

        if (kPosition < 1 || kPosition > arraySize) {
            System.out.println("Invalid k: must be between 1 and " + arraySize);
        } else {
            System.out.println(findKthSmallest(numbers, kPosition));
        }

        scanner.close();
    }

    public static int findKthSmallest(int[] numbers, int position) {
        selectionSortAscending(numbers);
        return numbers[position - 1];
    }

    public static void selectionSortAscending(int[] numbers) {
        for (int outer = 0; outer < numbers.length - 1; outer++) {
            int minIndex = outer;
            for (int inner = outer + 1; inner < numbers.length; inner++) {
                if (numbers[inner] < numbers[minIndex]) {
                    minIndex = inner;
                }
            }
            int temp = numbers[minIndex];
            numbers[minIndex] = numbers[outer];
            numbers[outer] = temp;
        }
    }
}