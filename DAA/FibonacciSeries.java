import java.util.Scanner; // Import the Scanner class for user input

public class FibonacciSeries {
    public static void main(String[] args) {
        int n1 = 0, n2 = 1, n3, i, number;

        // Create a Scanner object to read input from the console
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");

        // Read the integer input from the user
        number = input.nextInt();

        // Print the first two numbers of the series
        System.out.print(n1 + " " + n2 + " ");

        // Loop starts from 2 because 0 and 1 are already printed
        for (i = 2; i < number; ++i) {
            n3 = n1 + n2;
            System.out.print(n3 + " ");
            n1 = n2;
            n2 = n3;
        }
        
        // Close the scanner to prevent resource leaks
        input.close();
    }
}