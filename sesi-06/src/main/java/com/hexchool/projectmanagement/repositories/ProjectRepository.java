package main.java.com.hexchool.projectmanagement.repositories;
import main.java.com.hexchool.projectmanagement.models.Project;
import java.util.List;
import java.util.ArrayList;

public class ProjectRepository implements ICrudRepository {
    private List<Project> projects = new ArrayList<>();

    @Override
    public void create(Object obj) {
        projects.add((Project) obj);
    }

    @Override
    public Object read(Integer id) {
        for (Project project : projects) {
            if (project.getId().equals(id)) {
                return project;
            }
        }
        return null;
    }

    @Override
    public void update(Integer id, Object obj) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {
                projects.set(i, (Project) obj);
                break;
            }
        }
    }

    @Override
    public void delete(Integer id) {
        projects.removeIf(project -> project.getId().equals(id));
    }
}
