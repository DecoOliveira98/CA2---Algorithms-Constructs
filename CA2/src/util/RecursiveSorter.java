package util;

import java.util.ArrayList;
import java.util.List;

import model.Employee;

public class RecursiveSorter {

    // Returns a NEW sorted list. The original list is not changed.
    public static List<Employee> mergeSort(List<Employee> list) {
        // Base case: 0 or 1 element is already sorted
        if (list.size() <= 1) {
            return new ArrayList<>(list);
        }

        int middle = list.size() / 2;

        // Recursive case: sort each half separately
        List<Employee> left = mergeSort(list.subList(0, middle));
        List<Employee> right = mergeSort(list.subList(middle, list.size()));

        // Join the two sorted halves
        return merge(left, right);
    }

    private static List<Employee> merge(List<Employee> left, List<Employee> right) {
        List<Employee> result = new ArrayList<>();
        int i = 0; // position in left
        int j = 0; // position in right

        // Always take the smaller name from the front of the two lists
        while (i < left.size() && j < right.size()) {
            if (left.get(i).getName().compareToIgnoreCase(right.get(j).getName()) <= 0) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        // One list is finished, copy what is left of the other
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }
        return result;
    }
}