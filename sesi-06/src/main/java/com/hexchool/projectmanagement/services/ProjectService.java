package main.java.com.hexchool.projectmanagement.services;
import main.java.com.hexchool.projectmanagement.models.Project;
import main.java.com.hexchool.projectmanagement.repositories.ProjectRepository;

public class ProjectService extends BaseService {
    private ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public void create(Project project) {
        this.validateNumber(project.getId());
        this.projectRepository.create(project);
    }
}
