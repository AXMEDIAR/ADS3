import java.util.Scanner;

public class OptimalShippingCapacityFinder {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter number of packages: ");
        int packageCount = inputScanner.nextInt();

        int[] packageWeights = new int[packageCount];
        System.out.println("Enter " + packageCount + " package weights:");
        for (int position = 0; position < packageCount; position++) {
            packageWeights[position] = inputScanner.nextInt();
        }

        System.out.print("Enter number of shipping days: ");
        int shippingDays = inputScanner.nextInt();

        System.out.println(findMinimumShippingCapacity(packageWeights, shippingDays));

        inputScanner.close();
    }

    // Finds the smallest daily capacity that ships all packages within the allowed number of days,
    // using binary search between the heaviest single package and the total weight of all packages
    public static int findMinimumShippingCapacity(int[] packageWeights, int shippingDays) {
        int lowerBound = findMaximumWeight(packageWeights);
        int upperBound = calculateTotalWeight(packageWeights);

        while (lowerBound < upperBound) {
            int candidateCapacity = lowerBound + (upperBound - lowerBound) / 2;
            int requiredDays = calculateRequiredShippingDays(packageWeights, candidateCapacity);

            if (requiredDays <= shippingDays) {
                upperBound = candidateCapacity;
            } else {
                lowerBound = candidateCapacity + 1;
            }
        }

        return lowerBound;
    }

    // Finds the heaviest single package (the smallest capacity that could ever work)
    public static int findMaximumWeight(int[] packageWeights) {
        int maximumWeight = packageWeights[0];
        for (int position = 1; position < packageWeights.length; position++) {
            if (packageWeights[position] > maximumWeight) {
                maximumWeight = packageWeights[position];
            }
        }
        return maximumWeight;
    }

    // Calculates the total weight of all packages (the largest capacity that could ever be needed)
    public static int calculateTotalWeight(int[] packageWeights) {
        int totalWeight = 0;
        for (int weight : packageWeights) {
            totalWeight += weight;
        }
        return totalWeight;
    }

    // Calculates how many days are needed to ship all packages given a fixed daily capacity
    public static int calculateRequiredShippingDays(int[] packageWeights, int dailyCapacity) {
        int daysNeeded = 1;
        int currentDayLoad = 0;

        for (int weight : packageWeights) {
            if (currentDayLoad + weight > dailyCapacity) {
                daysNeeded++;
                currentDayLoad = 0;
            }
            currentDayLoad += weight;
        }

        return daysNeeded;
    }
}
