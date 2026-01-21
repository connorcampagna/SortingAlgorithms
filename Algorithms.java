public class Algorithms {

    public static int[] InsertionSort(int[] arr) {
        int size = arr.length;
        for(int j = 1; j < size; j++) {
            int key = arr[j];
            int i = j - 1;
            while(i >= 0 && arr[i] > key) {
                arr[i + 1] = arr[i];
                i = i - 1;
            }
            arr[i + 1] = key;
        }
        return arr;
    }

    public static int[] InsertionSortDescending(int[] arr) {
        int size = arr.length;
        for(int j = 1; j < size; j++) {
            int key = arr[j];
            int i = j - 1;
            while(i >= 0 && arr[i] < key) {
                // flipped the > to < when comparing key and arr[i] for descending order
                arr[i + 1] = arr[i];
                i = i - 1;
            }
            arr[i + 1] = key;
        }

        return arr;
    }



    /*
        SELECTION-SORT(A)
        n := length(A)
        for i := 0 to n - 2 do
            minIndex := i
            for j := i + 1 to n - 1 do
                if A[j] < A[minIndex] then
                    minIndex := j
            if minIndex != i then
                swap A[i] and A[minIndex]
         return A
     */

    public static int[] SelectionSort(int[] arr) {
        int size = arr.length;
        for(int i = 0; i < size - 1; i++) {
            int minIndex = i;
            for(int j = i + 1; j < size; j++) { // O(n^2) here
                if(arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            if(minIndex != i) {
                // swap arr[i] and arr[minIndex]
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
        return arr;
    }





}
