package controller;

import java.io.IOException;
import java.util.*;

import model.Employee;
import model.EmployeeModel;
import model.EmployeeTree;
import view.ConsoleView;
import view.MenuOption;

public class AppController {

    private EmployeeModel model;
    private ConsoleView view;
    // Keeps the records added during this run, to display them
    private List<Employee> addedRecords = new ArrayList<>();

    public AppController(EmployeeModel model, ConsoleView view) {
        this.model = model;
        this.view = view;
    }

    public void run() {
        loadFile();

        boolean running = true;
        while (running) {
            Optional<MenuOption> choice = view.askMenuChoice();

            if (choice.isEmpty()) {
                view.showMessage("Invalid option. Please choose a number from the menu.");
                continue;
            }

            switch (choice.get()) {
                case SORT:
                    handleSort();
                    break;
                case SEARCH:
                    handleSearch();
                    break;
                case ADD_RECORDS:
                    handleAdd();
                    break;
                case CREATE_BINARY_TREE:
                    handleTree();
                    break;
                case EXIT:
                    view.showMessage("Goodbye!");
                    running = false;
                    break;
            }
        }
    }

    // Keeps asking for the filename until the file is read successfully
    private void loadFile() {
        boolean loaded = false;
        while (!loaded) {
            String filename = view.askFilename();
            try {
                int skipped = model.loadFromFile(filename);
                view.showMessage("File read successfully");
                if (skipped > 0) {
                    view.showMessage("Warning: " + skipped + " invalid line(s) were skipped.");
                }
                loaded = true;
            } catch (IOException e) {
                view.showMessage("Could not read file: " + filename + ". Try again.");
            }
        }
    }

    // Handles the sorting functionality
    private void handleSort() {
        view.showMessage("SORT selected");
        model.sort();
        view.showEmployees("First 20 names (alphabetical order):", model.getFirst(20));
    }

    // Handles the search functionality
    private void handleSearch() {
        view.showMessage("SEARCH selected");
        String name = view.askName("Enter the full name to search:");

        if (name.isEmpty()) {
            view.showMessage("Name cannot be empty.");
            return;
        }

        Employee found = model.search(name);
        if (found == null) {
            view.showMessage("No employee found with the name: " + name);
        } else {
            view.showMessage("Found: " + found.getName());
            view.showMessage("Manager Type: " + found.getManagerType());
            view.showMessage("Department: " + found.getDepartment());
        }
    }

    // Handles adding a new employee with validation
    private void handleAdd() {
        view.showMessage("ADD RECORDS selected");

        String name = view.askName("Enter the new employee's name:");
        // Only letters, spaces, dots, apostrophes and hyphens are allowed
        if (name.isEmpty() || !name.matches("[\\p{L} .'-]+")) {
            view.showMessage("Invalid name. Use letters only. Record not added.");
            return;
        }

        Optional<String> managerType = view.askManagerType(model.getManagerTypes());
        if (managerType.isEmpty() || !model.isValidManagerType(managerType.get())) {
            view.showMessage("Invalid Manager Type. Record not added.");
            return;
        }

        Optional<String> department = view.askDepartment(model.getDepartments());
        if (department.isEmpty() || !model.isValidDepartment(department.get())) {
            view.showMessage("Department does not exist. Record not added.");
            return;
        }

        Employee employee = new Employee(name, managerType.get(), department.get());
        model.add(employee);
        addedRecords.add(employee);

        view.showMessage("Record added successfully.");
        view.showEmployees("Newly added records:", addedRecords);
    }

    // Handles the binary tree functionality
    private void handleTree() {
        view.showMessage("Create a binary tree selected");

        if (model.size() < 20) {
            view.showMessage("At least 20 records are needed (found " + model.size() + ").");
            return;
        }

        EmployeeTree tree = model.buildTree();
        view.showTree(tree.levelOrder(), tree.height(), tree.size());
    }
}