package controller;

import service.TaskService;
import view.TaskManagementView;

/**
 * Coordinates user actions between the view and the service layer.
 */
public class TaskController {

    private final TaskService service;
    private final TaskManagementView view;

    public TaskController(TaskService service, TaskManagementView view) {
        if (service == null || view == null) {
            throw new IllegalArgumentException(
                    "Service and view must not be null.");
        }
        this.service = service;
        this.view = view;
    }

    public void run() {
        boolean running = true;

        while (running) {
            view.displayMenu();
            int choice = view.readMenuChoice();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    deleteTask();
                    break;
                case 3:
                    view.displayTasks(service.getTasks());
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    break;
            }
        }
    }

    private void addTask() {
        view.displayAddTitle();

        String requirementName = view.readValue("Requirement Name: ");
        String taskTypeId = view.readValue("Task Type: ");
        String date = view.readValue("Date: ");
        String planFrom = view.readValue("From: ");
        String planTo = view.readValue("To: ");
        String assignee = view.readValue("Assignee: ");
        String reviewer = view.readValue("Reviewer: ");

        try {
            int id = service.addTask(requirementName, assignee, reviewer,
                    taskTypeId, date, planFrom, planTo);
            view.displayAddSuccess(id);
        } catch (IllegalArgumentException exception) {
            view.displayError(exception.getMessage());
        }
    }

    private void deleteTask() {
        view.displayDeleteTitle();
        String id = view.readValue("ID: ");

        try {
            service.deleteTask(id);
            view.displayDeleteSuccess();
        } catch (IllegalArgumentException exception) {
            view.displayError(exception.getMessage());
        }
    }
}
