package util;

import java.util.List;

import model.Employee;

public class RecursiveSearcher {

    // Returns the position of the employee in the list, or -1 if not found.
    // The list MUST already be sorted by name.
    public static int binarySearch(List<Employee> sorted, String name) {
        return binarySearch(sorted, name.trim(), 0, sorted.size() - 1);
    }

    private static int binarySearch(List<Employee> sorted, String name, int low, int high) {
        // Base case: nothing left to search
        if (low > high) {
            return -1;
        }

        int middle = (low + high) / 2;
        int result = name.compareToIgnoreCase(sorted.get(middle).getName());

        if (result == 0) {
            return middle; // found it
        } else if (result < 0) {
            return binarySearch(sorted, name, low, middle - 1); // search the left half
        } else {
            return binarySearch(sorted, name, middle + 1, high); // search the right half
        }
    }
}