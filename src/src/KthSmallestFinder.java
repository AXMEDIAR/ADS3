import java.util.Scanner;

public class KthSmallestFinder {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int arraySize = inputScanner.nextInt();

        int[] arrayValues = new int[arraySize];
        System.out.println("Enter " + arraySize + " integers:");
        for (int position = 0; position < arraySize; position++) {
            arrayValues[position] = inputScanner.nextInt();
        }

        System.out.print("Enter k: ");
        int kthPosition = inputScanner.nextInt();

        sortValuesAscending(arrayValues);

        System.out.println(arrayValues[kthPosition - 1]);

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
}