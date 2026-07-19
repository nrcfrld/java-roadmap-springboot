package main.com.hexchool.projectmanagement.repositories;
import main.com.hexchool.projectmanagement.models.Project;
import java.util.ArrayList;
import java.util.List;

public class ProjectRepository {
    private List<Project> projects = new ArrayList<>(); // Database

    public ProjectRepository() {
        // Mock Data
        Project project1 = new Project();
        project1.setId(1);
        project1.setName("Project A");
        projects.add(project1);

        Project project2 = new Project();
        project2.setId(2);
        project2.setName("Project B");
        projects.add(project2);
    }

    public void add(Project project) {
        projects.add(project);
    }

    public List<Project> getAll(){
        return this.projects;
    }

    public Project getById(Integer id){
        // Search for the project with the given ID
        for(Project project : this.projects){
            if(project.getId() == id){
                return project;
            }
        }

        return null;
    }
}
