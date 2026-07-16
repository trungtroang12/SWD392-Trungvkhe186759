package repository;

import java.util.List;
import model.Task;

/**
 * Defines storage operations required by the task-management use cases.
 */
public interface TaskRepository {

    void add(Task task);

    boolean deleteById(int id);

    List<Task> findAll();
}
