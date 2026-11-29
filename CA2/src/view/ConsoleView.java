package view;

import java.util.Optional;
import java.util.Scanner;
import java.util.List;
import model.Employee;

public class ConsoleView {
    // Scanner for reading user input from the console

    private final Scanner scanner = new Scanner(System.in);

    public String askFilename() {
        System.out.println("Please enter the filename to read:");
        return scanner.nextLine().trim();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    // Method to ask the user for a menu choice and return the corresponding
    // MenuOption
    public Optional<MenuOption> askMenuChoice() {
        System.out.println();
        System.out.println("Do You wish to SORT or SEARCH:");
        for (MenuOption option : MenuOption.values()) {
            System.out.println(option.getCode() + ". " + option.getText());
        }
        String input = scanner.nextLine().trim();
        try {
            return MenuOption.fromCode(Integer.parseInt(input));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    public void showEmployees(String title, List<Employee> list) {
        System.out.println(title);
        int number = 1;
        for (Employee e : list) {
            System.out.println(number + ". " + e);
            number++;
        }
    }

    // Method to ask the user for a name and return it
    public String askName(String prompt) {
        System.out.println(prompt);
        return scanner.nextLine().trim();
    }

    public Optional<String> askManagerType(List<String> options) {
        System.out.println("Choose Manager Type:");
        return askFromList(options);
    }

    public Optional<String> askDepartment(List<String> options) {
        System.out.println("Choose Department:");
        return askFromList(options);
    }

    // Shows a numbered list and returns the chosen option, or empty if the input is
    // invalid
    private Optional<String> askFromList(List<String> options) {
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i));
        }
        String input = scanner.nextLine().trim();
        try {
            int number = Integer.parseInt(input);
            if (number >= 1 && number <= options.size()) {
                return Optional.of(options.get(number - 1));
            }
        } catch (NumberFormatException e) {
            // not a number: falls through to the "invalid" result below
        }
        return Optional.empty();
    }

    public void showTree(List<List<Employee>> levels, int height, int nodeCount) {
        System.out.println("Employee hierarchy (level-order traversal):");
        int levelNumber = 1;
        for (List<Employee> level : levels) {
            System.out.println("Level " + levelNumber + ":");
            for (Employee e : level) {
                System.out.println("   " + e);
            }
            levelNumber++;
        }
        System.out.println("Tree height (levels): " + height);
        System.out.println("Total node count: " + nodeCount);
    }
}