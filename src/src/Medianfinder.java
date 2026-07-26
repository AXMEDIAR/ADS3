import java.util.Scanner;

public class Medianfinder {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int arraySize = inputScanner.nextInt();

        int[] arrayValues = new int[arraySize];
        System.out.println("Enter " + arraySize + " integers:");
        for (int position = 0; position < arraySize; position++) {
            arrayValues[position] = inputScanner.nextInt();
        }

        sortValuesAscending(arrayValues);

        double medianValue = calculateMedian(arrayValues);
        if (medianValue == Math.floor(medianValue)) {
            System.out.println((int) medianValue);
        } else {
            System.out.println(medianValue);
        }

        inputScanner.close();
    }

    // Sorts an integer array in ascending order (manual bubble sort, no built-in sort methods)
    public static void sortValuesAscending(int[] values) {
        int valuesCount = values.length;
        for (int outerPass = 0; outerPass < valuesCount - 1; outerPass++) {
            for (int innerPass = 0; innerPass < valuesCount - 1 - outerPass; innerPass++) {
                if (values[innerPass] > values[innerPass + 1]) {
                    int temporaryValue = values[innerPass];
                    values[innerPass] = values[innerPass + 1];
                    values[innerPass + 1] = temporaryValue;
                }
            }
        }
    }

    // Finds the median of an already sorted array (averages the two middle values when size is even)
    public static double calculateMedian(int[] sortedValues) {
        int valuesCount = sortedValues.length;
        int middleIndex = valuesCount / 2;

        if (valuesCount % 2 == 1) {
            return sortedValues[middleIndex];
        } else {
            return (sortedValues[middleIndex - 1] + sortedValues[middleIndex]) / 2.0;
        }
    }
}
