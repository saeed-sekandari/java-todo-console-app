import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // This ArrayList stores all tasks entered by the user
    private ArrayList<String> todoList = new ArrayList<>();

    // Main controller method that manages the menu and user interaction
    public void manageTodoList() {

        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("Welcome to the TODO List Application!");

        // Infinite loop to keep showing the menu until user exits
        while (true) {

            // Display available options
            displayMenu();

            // Read user choice
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume leftover newline

            // Handle user choice using switch
            switch (choice) {

                case 1:
                    addTask(scanner); // Add a new task
                    break;

                case 2:
                    removeTask(scanner); // Remove an existing task
                    break;

                case 3:
                    displayTasks(); // Display all tasks
                    break;

                case 4:
                    // Exit the application
                    System.out.println("Exiting the TODO List Application. Goodbye!");
                    return;

                default:
                    // Handle invalid menu option
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Displays the main menu options
    private void displayMenu() {
        System.out.println("TODO List Menu:");
        System.out.println("1. Add a task");
        System.out.println("2. Remove a task");
        System.out.println("3. Display tasks");
        System.out.println("4. Exit");
        System.out.println("Enter your choice:");
    }

    // Adds a new task to the TODO list
    private void addTask(Scanner scanner) {

        System.out.println("Enter the task:");

        // Read task from user
        String task = scanner.nextLine();

        // Add task to the list
        todoList.add(task);

        System.out.println("Task added successfully!");
    }

    // Removes a task based on user input
    private void removeTask(Scanner scanner) {

        // If no tasks exist, stop the method
        if (todoList.isEmpty()) {
            System.out.println("No tasks to remove.");
            return;
        }

        // Show current tasks
        displayTasks();

        System.out.println("Enter the task number to remove:");

        int number = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Validate task number before removing
        if (number >= 1 && number <= todoList.size()) {

            // Subtract 1 because ArrayList index starts at 0
            todoList.remove(number - 1);

            System.out.println("Task removed successfully!");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // Displays all tasks in numbered format
    private void displayTasks() {

        // If list is empty, inform user
        if (todoList.isEmpty()) {
            System.out.println("TODO List is empty.");
            return;
        }

        System.out.println("TODO List:");

        // Loop through tasks and print them with numbering
        for (int i = 0; i < todoList.size(); i++) {
            System.out.println((i + 1) + ". " + todoList.get(i));
        }
    }

    // Program entry point
    public static void main(String[] args) {
        Main app = new Main();
        app.manageTodoList();
    }
}