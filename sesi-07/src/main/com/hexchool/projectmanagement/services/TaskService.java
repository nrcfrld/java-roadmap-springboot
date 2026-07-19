package main.com.hexchool.projectmanagement.services;
import main.com.hexchool.projectmanagement.repositories.TaskRepository;
import main.com.hexchool.projectmanagement.models.Task;
import java.util.List;

public class TaskService {
    private TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public void add(Task task) {
        taskRepository.add(task);
    }

    public List<Task> getAll() {
        return taskRepository.getAll();
    }

    public List<Task> getTasksByProjectId(Integer projectId){
        return taskRepository.getTasksByProjectId(projectId);
    }
}
