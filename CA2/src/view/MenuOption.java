package view;

import java.util.Optional;

/**
 * Enum representing menu options for the application.
 */
public enum MenuOption {
    // Enum constants representing menu options
    SORT(1, "SORT"),
    SEARCH(2, "SEARCH"),
    ADD_RECORDS(3, "ADD RECORDS"),
    CREATE_BINARY_TREE(4, "Create a binary tree"),
    EXIT(5, "EXIT");

    // Fields for the code and text associated with each menu option
    private final int code;
    private final String text;

    // Constructor for the MenuOption enum
    MenuOption(int code, String text) {
        this.code = code;
        this.text = text;
    }

    // Getter methods for the code and text fields
    public int getCode() {
        return code;
    }

    public String getText() {
        return text;
    }

    // Static method to retrieve a MenuOption based on its code
    public static Optional<MenuOption> fromCode(int code) {
        for (MenuOption option : values()) {
            if (option.code == code) {
                return Optional.of(option);
            }
        }
        return Optional.empty();
    }
}