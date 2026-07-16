package app;

import controller.TaskController;
import repository.InMemoryTaskRepository;
import repository.TaskRepository;
import service.TaskService;
import view.TaskManagementView;

/**
 * Application entry point and composition root.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        TaskRepository repository = new InMemoryTaskRepository();
        TaskService service = new TaskService(repository);
        TaskManagementView view = new TaskManagementView();
        TaskController controller = new TaskController(service, view);

        controller.run();
    }
}
