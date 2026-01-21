import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;

public class TimeSortingAlgorithms {

    public static void main(String[] args) {
        String[] files = { "int10.txt", "int20k.txt", "int50.txt", "int100.txt", "int1000.txt" };

        for (int i = 0; i < files.length; i++) {
            int[] data = readArray(files[i]);
            System.out.println("------------------------------");
            System.out.println("Time taken to sort " + files[i] + ":\n");

            // Insertion Sort
            int[] data1 = Arrays.copyOf(data, data.length);
            long time1 = System.nanoTime();
            Algorithms.InsertionSort(data1);
            long time2 = System.nanoTime();
            double insertionTime = (time2 - time1) / 1_000_000.0;
            System.out.println("InsertionSort: " + insertionTime + " milliseconds");

            // Time SelectionSort
            int[] data2 = Arrays.copyOf(data, data.length);
            long time3 = System.nanoTime();
            Algorithms.SelectionSort(data2);
            long time4 = System.nanoTime();
            double selectionTime = (time4 - time3) / 1_000_000.0;
            System.out.println("SelectionSort: " + selectionTime + " milliseconds");

            System.out.println();
        }
    }

    public static int[] copyArray(ArrayList<Integer> data) {
        int n = data.size();
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = data.get(i);
        }
        return res;
    }

    public static int[] readArray(String path) {
        try {
            Scanner sc = new Scanner(new File(path));
            ArrayList<Integer> data = new ArrayList<Integer>();
            while (sc.hasNextInt()) {
                data.add(sc.nextInt());
            }
            return copyArray(data);
        } catch (FileNotFoundException e) {
            System.out.println("Could not find the file: " + e.getMessage());
            return new int[0];
        }

    }
}
