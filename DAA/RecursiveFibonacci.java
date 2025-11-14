import java.util.Scanner;

public class RecursiveFibonacci {

    // Static variables to maintain state across recursive calls,
    // mimicking the static local variables in the C++ function.
    private static int n1 = 0, n2 = 1, n3;

    /**
     * Recursively prints the next 'count' numbers of the Fibonacci series.
     */
    public static void printFibonacci(int count) {
        if (count > 0) {
            n3 = n1 + n2;
            n1 = n2;
            n2 = n3;
            System.out.print(n3 + " ");
            printFibonacci(count - 1); // Recursive call
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();

        System.out.print("Fibonacci Series: 0 1 ");

        // Record start time
        long startTime = System.nanoTime();

        // n-2 because 2 numbers are already printed
        if (n > 2) {
            printFibonacci(n - 2);
        }

        // Record end time and calculate duration in microseconds
        long endTime = System.nanoTime();
        long durationInMicroseconds = (endTime - startTime) / 1000;

        System.out.println("\nElapsed Time: " + durationInMicroseconds + " microseconds");

        // This is a simplified estimation mimicking the C++ logic.
        // It represents the recursive call depth, not the actual JVM stack memory.
        // The size of an int in Java is fixed at 4 bytes.
        long estimatedSpace = 4L * 3 * (n > 2 ? n - 2 : 0);
        System.out.println("Estimated Space Used: " + estimatedSpace + " bytes");

        input.close();
    }
}