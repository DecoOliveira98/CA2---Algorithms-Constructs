package model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import util.RecursiveSorter;
import util.RecursiveSearcher;

public class EmployeeModel {
    /* Model for managing employee data */
    // The list that stores all people read from the file
    private List<Employee> employees = new ArrayList<>();

    // Valid options, filled while reading the file
    private List<String> managerTypes = new ArrayList<>();
    private List<String> departments = new ArrayList<>();
    // Binary search only works if the list is sorted
    private boolean sorted = false;

    // Reads the file. Returns how many invalid lines were skipped.
    public int loadFromFile(String filename) throws IOException {

        employees.clear();
        managerTypes.clear();
        departments.clear();
        sorted = false;
        int skipped = 0;

        BufferedReader reader = new BufferedReader(new FileReader(filename));
        reader.readLine(); // skip the header line

        String line;
        while ((line = reader.readLine()) != null) {
            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split(",", -1);
            if (parts.length < 9) {
                skipped++;
                continue;
            }

            // Columns: 0 first name, 1 last name, 5 department, 7 job title
            String name = parts[0].trim() + " " + parts[1].trim();
            String department = parts[5].trim();
            String managerType = parts[7].trim();

            if (department.isEmpty() || managerType.isEmpty()) {
                skipped++;
                continue;
            }

            employees.add(new Employee(name, managerType, department));

            if (!managerTypes.contains(managerType)) {
                managerTypes.add(managerType);
            }
            if (!departments.contains(department)) {
                departments.add(department);
            }
        }
        reader.close();

        Collections.sort(managerTypes);
        Collections.sort(departments);
        return skipped;
    }

    public int size() {
        return employees.size();
    }

    public List<String> getManagerTypes() {
        return managerTypes;
    }

    public List<String> getDepartments() {
        return departments;
    }

    public boolean isValidManagerType(String type) {
        return managerTypes.contains(type);
    }

    public boolean isValidDepartment(String department) {
        return departments.contains(department);
    }

    // Sorts all employees alphabetically with recursive merge sort
    public void sort() {
        employees = RecursiveSorter.mergeSort(employees);
        sorted = true;
    }

    // Returns the first n employees of the list
    public List<Employee> getFirst(int n) {
        int end = Math.min(n, employees.size());
        return new ArrayList<>(employees.subList(0, end));
    }

    // Searches by name. Sorts first if the list is not sorted yet.
    public Employee search(String name) {
        if (!sorted) {
            sort();
        }
        int index = RecursiveSearcher.binarySearch(employees, name);
        if (index == -1) {
            return null;
        }
        return employees.get(index);
    }

    // Adds a new employee. The list is no longer sorted after this.
    public void add(Employee employee) {
        employees.add(employee);
        sorted = false;
    }

    // Builds the hierarchy tree from all employees using level-order insertion
    public EmployeeTree buildTree() {
        EmployeeTree tree = new EmployeeTree();
        for (Employee e : employees) {
            tree.insert(e);
        }
        return tree;
    }
}