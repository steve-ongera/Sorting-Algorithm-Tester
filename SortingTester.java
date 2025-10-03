import java.util.Scanner;

public class SortingTester {

    static class SortStats {
        int comparisons = 0;
        int swaps = 0;
    }

    // ===== Bubble Sort =====
    public static void bubbleSort(int[] arr, SortStats stats) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                stats.comparisons++;
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1, stats);
                }
            }
        }
    }

    // ===== Insertion Sort =====
    public static void insertionSort(int[] arr, SortStats stats) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0) {
                stats.comparisons++;
                if (arr[j] > key) {
                    arr[j + 1] = arr[j];
                    stats.swaps++;
                    j--;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }
    }

    // ===== Merge Sort =====
    public static void mergeSort(int[] arr, int left, int right, SortStats stats) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid, stats);
            mergeSort(arr, mid + 1, right, stats);
            merge(arr, left, mid, right, stats);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right, SortStats stats) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            stats.comparisons++;
            if (L[i] <= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // ===== Quick Sort =====
    public static void quickSort(int[] arr, int low, int high, SortStats stats) {
        if (low < high) {
            int pi = partition(arr, low, high, stats);
            quickSort(arr, low, pi - 1, stats);
            quickSort(arr, pi + 1, high, stats);
        }
    }

    private static int partition(int[] arr, int low, int high, SortStats stats) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            stats.comparisons++;
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j, stats);
            }
        }
        swap(arr, i + 1, high, stats);
        return i + 1;
    }

    // ===== Helper =====
    private static void swap(int[] arr, int i, int j, SortStats stats) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        stats.swaps++;
    }

    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // ===== Main Program =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\nChoose Sorting Algorithm:");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Insertion Sort");
        System.out.println("3. Merge Sort");
        System.out.println("4. Quick Sort");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        SortStats stats = new SortStats();

        switch (choice) {
            case 1:
                bubbleSort(arr, stats);
                break;
            case 2:
                insertionSort(arr, stats);
                break;
            case 3:
                mergeSort(arr, 0, n - 1, stats);
                break;
            case 4:
                quickSort(arr, 0, n - 1, stats);
                break;
            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        System.out.println("\nSorted Array:");
        printArray(arr);
        System.out.println("Comparisons: " + stats.comparisons);
        System.out.println("Swaps: " + stats.swaps);

        sc.close();
    }
}
