import java.util.*;

class FisherYatesExample {
    public static void main(String[] args) {
        int[] cards = {1, 2, 3, 4, 5}; // Our "deck of cards"

        System.out.println("Original: " + Arrays.toString(cards));

        shuffle(cards); // Apply Fisher–Yates shuffle

        System.out.println("Shuffled: " + Arrays.toString(cards));
    }

    // Fisher–Yates Shuffle Algorithm
    public static void shuffle(int[] arr) {
        Random rand = new Random();

        // Start from the last index and go backwards
        for (int i = arr.length - 1; i > 0; i--) {
            // Pick a random index between 0 and i
            int j = rand.nextInt(i + 1);

            // Swap arr[i] with arr[j]
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}
