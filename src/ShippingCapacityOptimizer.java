import java.util.Scanner;

public class ShippingCapacityOptimizer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of packages: ");
        int packageCount = scanner.nextInt();

        int[] packageWeights = new int[packageCount];
        System.out.println("Enter weight of each package:");
        for (int index = 0; index < packageCount; index++) {
            packageWeights[index] = scanner.nextInt();
        }

        System.out.print("Enter number of days to ship all packages: ");
        int dayLimit = scanner.nextInt();

        System.out.println(findMinimumCapacity(packageWeights, dayLimit));

        scanner.close();
    }

    public static int findMinimumCapacity(int[] packageWeights, int dayLimit) {
        int lowerBound = 0;
        int upperBound = 0;

        for (int index = 0; index < packageWeights.length; index++) {
            if (packageWeights[index] > lowerBound) {
                lowerBound = packageWeights[index];
            }
            upperBound += packageWeights[index];
        }

        int minimumCapacity = upperBound;

        while (lowerBound <= upperBound) {
            int midCapacity = lowerBound + (upperBound - lowerBound) / 2;

            if (canShipWithinDays(packageWeights, dayLimit, midCapacity)) {
                minimumCapacity = midCapacity;
                upperBound = midCapacity - 1;
            } else {
                lowerBound = midCapacity + 1;
            }
        }

        return minimumCapacity;
    }

    public static boolean canShipWithinDays(int[] packageWeights, int dayLimit, int truckCapacity) {
        int daysRequired = 1;
        int currentDayLoad = 0;

        for (int index = 0; index < packageWeights.length; index++) {
            if (currentDayLoad + packageWeights[index] > truckCapacity) {
                daysRequired++;
                currentDayLoad = 0;
            }
            currentDayLoad += packageWeights[index];
        }

        return daysRequired <= dayLimit;
    }
}