package view;

import java.util.List;
import java.util.Scanner;
import model.Task;

/**
 * Handles all console input and output for the application.
 */
public class TaskManagementView {

    private final Scanner scanner;

    public TaskManagementView() {
        this(new Scanner(System.in));
    }

    TaskManagementView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayMenu() {
        System.out.println("========= Task program =========");
        System.out.println("1. Add Task");
        System.out.println("2. Delete Task");
        System.out.println("3. Display Task");
        System.out.println("4. Exit");
    }

    public int readMenuChoice() {
        while (true) {
            System.out.print("Enter your choice: ");
            String value = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(value);
                if (choice >= 1 && choice <= 4) {
                    return choice;
                }
            } catch (NumberFormatException exception) {
                // The common validation message is printed below.
            }

            System.out.println("Please enter a number from 1 to 4.");
        }
    }

    public String readValue(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input must not be empty.");
        }
    }

    public void displayAddTitle() {
        System.out.println("------------ Add Task ---------------");
    }

    public void displayDeleteTitle() {
        System.out.println("--------- Delete Task ---------");
    }

    public void displayTasks(List<Task> tasks) {
        System.out.println(
                "-------------------------------- Task --------------------------------");
        System.out.printf("%-5s %-20s %-12s %-12s %-8s %-15s %-15s%n",
                "ID", "Name", "Task Type", "Date", "Time",
                "Assignee", "Reviewer");

        for (Task task : tasks) {
            System.out.printf(
                    "%-5d %-20s %-12s %-12s %-8.1f %-15s %-15s%n",
                    task.getId(),
                    task.getRequirementName(),
                    task.getTaskTypeName(),
                    task.getDate(),
                    task.getTime(),
                    task.getAssignee(),
                    task.getReviewer());
        }
    }

    public void displayAddSuccess(int id) {
        System.out.println("Add successful. ID: " + id);
    }

    public void displayDeleteSuccess() {
        System.out.println("Delete successful.");
    }

    public void displayError(String message) {
        System.out.println("Error: " + message);
    }
}
