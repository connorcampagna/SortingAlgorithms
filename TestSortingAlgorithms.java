import java.util.Arrays;

public class TestSortingAlgorithms {

    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6};

        // Insertion Sort - O(n) when already sorted, otherwise worst and best case is O(n^2)
        System.out.println("\nINSERTION SORT\nOriginal array: " + Arrays.toString(arr) +"\nSorted Array: " + Arrays.toString(Algorithms.InsertionSort(arr)));
        // Selection Sort - O(n^2) in all cases due to nested loop, it is not stable and sorts in place
        System.out.println("\nSELECTION SORT\nOriginal array: " + Arrays.toString(arr) +"\nSorted Array: " + Arrays.toString(Algorithms.SelectionSort(arr)));



    }
}
