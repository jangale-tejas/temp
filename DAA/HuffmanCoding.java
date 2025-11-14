import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;

// Node class for the Huffman Tree
// Implements Comparable to be used in a PriorityQueue (min-heap)
class Node implements Comparable<Node> {
    char ch;
    int freq;
    Node left, right;

    public Node(char ch, int freq, Node left, Node right) {
        this.ch = ch;
        this.freq = freq;
        this.left = left;
        this.right = right;
    }

    // A leaf node is a node with a valid character
    public boolean isLeaf() {
        return this.left == null && this.right == null;
    }

    // Compare nodes based on frequency for the min-heap
    @Override
    public int compareTo(Node other) {
        return this.freq - other.freq;
    }
}

public class HuffmanCoding {

    /**
     * Recursively traverses the Huffman tree to generate codes for each character.
     * @param root The root of the Huffman tree (or subtree).
     * @param code The binary code string built so far.
     * @param huffmanCodes The map to store the generated codes.
     */
    public static void generateCodes(Node root, String code, Map<Character, String> huffmanCodes) {
        if (root == null) {
            return;
        }

        // If it's a leaf node, we have found a character and its code
        if (root.isLeaf()) {
            huffmanCodes.put(root.ch, code);
        }

        // Traverse left (append "0") and right (append "1")
        generateCodes(root.left, code + "0", huffmanCodes);
        generateCodes(root.right, code + "1", huffmanCodes);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the string to encode: ");
        String text = scanner.nextLine();
        scanner.close();

        // 1. Count frequency of each character
        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : text.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        // 2. Create a priority queue (min-heap) for the nodes
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue(), null, null));
        }

        // 3. Build the Huffman Tree
        while (pq.size() > 1) {
            // Extract the two nodes with the minimum frequency
            Node left = pq.poll();
            Node right = pq.poll();

            // Create a new internal node with a frequency equal to the sum
            // of the two nodes' frequencies. '\0' is a placeholder for internal nodes.
            Node sum = new Node('\0', left.freq + right.freq, left, right);
            pq.add(sum);
        }

        // The remaining node is the root of the Huffman Tree
        Node root = pq.peek();

        // 4. Generate Huffman codes by traversing the tree
        Map<Character, String> huffmanCodes = new HashMap<>();
        generateCodes(root, "", huffmanCodes);

        // Print the Huffman codes
        System.out.println("\nHuffman Codes:");
        for (Map.Entry<Character, String> entry : huffmanCodes.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // 5. Encode the input string
        // Using StringBuilder for efficient string concatenation
        StringBuilder encoded = new StringBuilder();
        for (char ch : text.toCharArray()) {
            encoded.append(huffmanCodes.get(ch));
        }

        System.out.println("\nEncoded string:\n" + encoded.toString());
    }
}