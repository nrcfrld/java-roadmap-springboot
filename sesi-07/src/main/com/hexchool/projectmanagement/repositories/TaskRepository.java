package main.com.hexchool.projectmanagement.repositories;
import main.com.hexchool.projectmanagement.models.Task;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {
    private List<Task> tasks = new ArrayList<>(); // Database

    public void add(Task task) {
        tasks.add(task);
    }

    public List<Task> getAll(){
        return this.tasks;
    }

    public List<Task> getTasksByProjectId(Integer projectId){
        List<Task> projectTasks = new ArrayList<>(); // Empty

        for(Task task : this.tasks){
            if(task.getProject().getId() == projectId){
                projectTasks.add(task);
            }
        }
        return projectTasks;
    }
}
