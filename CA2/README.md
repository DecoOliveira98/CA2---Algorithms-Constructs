# Department Store Employee Manager

Java console application developed for the CCT College Dublin CA2 (Algorithms and Constructs).
It manages the employees of a **department store**: it reads them from a text file, sorts them,
searches them, accepts new records and builds an employee hierarchy as a binary tree.

## Features

| Menu option             | What it does                                                                         | Technique        | Status |
| ----------------------- | ------------------------------------------------------------------------------------ | ---------------- | ------ |
| 1. SORT                 | Sorts all employees alphabetically and shows the first 20                            | Recursive sort   | Done   |
| 2. SEARCH               | Finds a person by name and shows Manager Type and Department                         | Recursive search | To do  |
| 3. ADD RECORDS          | Adds a new employee (name, manager type, department) with validation                 | Input validation | To do  |
| 4. Create a binary tree | Builds the hierarchy with level-order insertion, shows levels, height and node count | Binary tree      | To do  |
| 5. EXIT                 | Closes the program                                                                   | Enum menu        | Done   |

The menu is built from the `MenuOption` **enum**, so the options are defined in one place.

## Project structure (MVC)

```
CA2/src
├── App.java                      Entry point
├── Applicants_Form.txt           Sample data file
├── model
│   ├── Employee.java             Data of one person (name, manager type, department)
│   └── EmployeeModel.java        Reads the file and stores/validates the data
├── view
│   ├── MenuOption.java           Enum with the menu options
│   └── ConsoleView.java          Reads from and prints to the terminal
├── controller
│   └── AppController.java        Connects the View and the Model
└── util                          Sorting and searching algorithms
```

- **Model**: stores and processes the data. It never prints anything.
- **View**: only prints and reads keyboard input. It makes no decisions.
- **Controller**: receives the user's choice from the View and calls the Model.

## Data file

`Applicants_Form.txt` has a header line followed by one employee per line:

```
First name,Last name,Gender,Email,Salary,Department,Position,Job title,Company
```

The program uses the first and last name as the employee name, the **Job title** as the
Manager Type and the **Department** column as the Department. The valid Manager Types and
Departments are the ones that exist in the file.


## Author

Andre Oliveira da Cunha, 2024214 , CCT College Dublin.