import java.util.Scanner;

public class MedianFinder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int arraySize = scanner.nextInt();

        int[] numbers = new int[arraySize];
        System.out.println("Enter " + arraySize + " numbers:");
        for (int index = 0; index < arraySize; index++) {
            numbers[index] = scanner.nextInt();
        }

        double median = findMedian(numbers);

        if (median == (int) median) {
            System.out.println((int) median);
        } else {
            System.out.println(median);
        }

        scanner.close();
    }

    public static double findMedian(int[] numbers) {
        insertionSortAscending(numbers);
        int middle = numbers.length / 2;

        if (numbers.length % 2 == 1) {
            return numbers[middle];
        } else {
            return (numbers[middle - 1] + numbers[middle]) / 2.0;
        }
    }

    public static void insertionSortAscending(int[] numbers) {
        for (int outer = 1; outer < numbers.length; outer++) {
            int currentValue = numbers[outer];
            int inner = outer - 1;
            while (inner >= 0 && numbers[inner] > currentValue) {
                numbers[inner + 1] = numbers[inner];
                inner--;
            }
            numbers[inner + 1] = currentValue;
        }
    }
}