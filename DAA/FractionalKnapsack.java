import java.util.Arrays;
import java.util.Scanner;

// Item class to hold value and weight.
// It implements Comparable to define a "natural sorting order" based on value/weight ratio.
class Item implements Comparable<Item> {
    double value;
    double weight;
    double ratio; // value / weight

    public Item(double value, double weight) {
        this.value = value;
        this.weight = weight;
        this.ratio = value / weight;
    }

    // This method is used by Arrays.sort() to sort items in descending order of their ratio.
    @Override
    public int compareTo(Item other) {
        // We use Double.compare for safe comparison of double values.
        // Sorting in descending order means comparing the other item's ratio to this one's.
        return Double.compare(other.ratio, this.ratio);
    }
}

public class FractionalKnapsack {

    /**
     * Solves the fractional knapsack problem using a greedy approach.
     * @param n The number of items.
     * @param capacity The maximum capacity of the knapsack.
     * @param items An array of items.
     * @return The maximum possible value.
     */
    public static double solve(int n, double capacity, Item[] items) {
        // 1. Sort items by value/weight ratio in descending order.
        // The sorting logic is defined in the Item class's compareTo method.
        Arrays.sort(items);

        double totalValue = 0.0;

        // 2. Iterate through the sorted items and add them to the knapsack.
        for (Item item : items) {
            if (item.weight <= capacity) {
                // If the entire item can fit, take it all.
                capacity -= item.weight;
                totalValue += item.value;
            } else {
                // If only a fraction of the item can fit, take that fraction.
                totalValue += item.value * (capacity / item.weight);
                break; // Knapsack is now full.
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = scanner.nextInt();
        Item[] items = new Item[n];

        System.out.println("Enter value and weight of each item:");
        for (int i = 0; i < n; i++) {
            double value = scanner.nextDouble();
            double weight = scanner.nextDouble();
            items[i] = new Item(value, weight);
        }

        System.out.print("Enter capacity of knapsack: ");
        double capacity = scanner.nextDouble();

        double maxValue = solve(n, capacity, items);
        System.out.println("Maximum value in the knapsack = " + maxValue);

        scanner.close();
    }
}