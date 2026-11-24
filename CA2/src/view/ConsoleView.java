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
}