package service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import model.Task;
import repository.TaskRepository;

/**
 * Implements validation and business rules for task management.
 */
public class TaskService {

    private static final DateTimeFormatter DATE_FORMATTER
            = DateTimeFormatter.ofPattern("dd-MM-uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);

    private final TaskRepository repository;
    private int nextId = 1;

    public TaskService(TaskRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("Repository must not be null.");
        }
        this.repository = repository;
    }

    public int addTask(String requirementName, String assignee,
            String reviewer, String taskTypeId, String date,
            String planFrom, String planTo) {
        checkNotEmpty(requirementName, "Requirement name");
        checkNotEmpty(assignee, "Assignee");
        checkNotEmpty(reviewer, "Reviewer");
        checkNotEmpty(taskTypeId, "Task type");
        checkNotEmpty(date, "Date");
        checkNotEmpty(planFrom, "Plan from");
        checkNotEmpty(planTo, "Plan to");

        int typeId;
        double from;
        double to;

        try {
            typeId = Integer.parseInt(taskTypeId);
            from = Double.parseDouble(planFrom);
            to = Double.parseDouble(planTo);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                    "Task type and plan time must be numbers.");
        }

        checkTaskType(typeId);
        checkDate(date);
        checkPlanTime(from, to);

        int id = nextId++;
        Task task = new Task(id, typeId, requirementName, date,
                from, to, assignee, reviewer);
        repository.add(task);
        return id;
    }

    public void deleteTask(String id) {
        checkNotEmpty(id, "Task ID");

        int taskId;
        try {
            taskId = Integer.parseInt(id);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Task ID must be an integer.");
        }

        if (!repository.deleteById(taskId)) {
            throw new IllegalArgumentException("Task ID does not exist.");
        }
    }

    public List<Task> getTasks() {
        return repository.findAll();
    }

    private void checkTaskType(int taskTypeId) {
        if (taskTypeId < 1 || taskTypeId > 4) {
            throw new IllegalArgumentException(
                    "Task type must be from 1 to 4.");
        }
    }

    private void checkNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    fieldName + " must not be empty.");
        }
    }

    private void checkDate(String date) {
        try {
            LocalDate.parse(date, DATE_FORMATTER);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException(
                    "Date must be valid and follow dd-MM-yyyy format.");
        }
    }

    private void checkPlanTime(double planFrom, double planTo) {
        if (planFrom < 8.0 || planFrom > 17.5) {
            throw new IllegalArgumentException(
                    "Plan from must be from 8.0 to 17.5.");
        }
        if (planTo < 8.0 || planTo > 17.5) {
            throw new IllegalArgumentException(
                    "Plan to must be from 8.0 to 17.5.");
        }
        if (!isHalfHour(planFrom) || !isHalfHour(planTo)) {
            throw new IllegalArgumentException(
                    "Plan time must have step 0.5.");
        }
        if (planFrom >= planTo) {
            throw new IllegalArgumentException(
                    "Plan from must be less than plan to.");
        }
    }

    private boolean isHalfHour(double value) {
        return value * 2 == Math.rint(value * 2);
    }
}
