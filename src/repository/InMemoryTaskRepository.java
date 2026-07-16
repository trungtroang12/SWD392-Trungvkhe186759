package repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.Task;

/**
 * Stores tasks in memory for the lifetime of the application.
 */
public class InMemoryTaskRepository implements TaskRepository {

    private final List<Task> tasks = new ArrayList<>();

    @Override
    public void add(Task task) {
        tasks.add(task);
    }

    @Override
    public boolean deleteById(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    @Override
    public List<Task> findAll() {
        List<Task> result = new ArrayList<>(tasks);
        result.sort(Comparator.comparingInt(Task::getId));
        return result;
    }
}
