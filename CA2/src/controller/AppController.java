package controller;

import java.io.IOException;
import java.util.Optional;

import model.EmployeeModel;
import view.ConsoleView;
import view.MenuOption;

public class AppController {

    private EmployeeModel model;
    private ConsoleView view;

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
                    view.showMessage("SEARCH selected");
                    break;
                case ADD_RECORDS:
                    view.showMessage("ADD RECORDS selected");
                    break;
                case CREATE_BINARY_TREE:
                    view.showMessage("Create a binary tree selected");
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

    private void handleSort() {
        view.showMessage("SORT selected");
        model.sort();
        view.showEmployees("First 20 names (alphabetical order):", model.getFirst(20));
    }
}