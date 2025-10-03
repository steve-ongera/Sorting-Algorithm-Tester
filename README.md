# Sorting Algorithm Tester

A Java program that implements and compares four classic sorting algorithms with performance statistics tracking.

## Features

- **Four Sorting Algorithms:**
  - Bubble Sort
  - Insertion Sort
  - Merge Sort
  - Quick Sort

- **Performance Metrics:**
  - Number of comparisons
  - Number of swaps/moves

## Requirements

- Java Development Kit (JDK) 8 or higher

## Compilation

```bash
javac SortingTester.java
```

## Usage

```bash
java SortingTester
```

### Input Format

1. Enter the number of elements
2. Enter the elements (space-separated or line-separated)
3. Choose a sorting algorithm:
   - `1` for Bubble Sort
   - `2` for Insertion Sort
   - `3` for Merge Sort
   - `4` for Quick Sort

### Example

```
Enter number of elements: 5
Enter elements:
64 34 25 12 22

Choose Sorting Algorithm:
1. Bubble Sort
2. Insertion Sort
3. Merge Sort
4. Quick Sort
Enter choice: 1

Sorted Array:
12 22 25 34 64
Comparisons: 10
Swaps: 8
```

## Algorithm Complexity

| Algorithm      | Best Case   | Average Case | Worst Case  | Space    |
|---------------|-------------|--------------|-------------|----------|
| Bubble Sort   | O(n²)       | O(n²)        | O(n²)       | O(1)     |
| Insertion Sort| O(n)        | O(n²)        | O(n²)       | O(1)     |
| Merge Sort    | O(n log n)  | O(n log n)   | O(n log n)  | O(n)     |
| Quick Sort    | O(n log n)  | O(n log n)   | O(n²)       | O(log n) |

## License

This project is open source and available for educational purposes.