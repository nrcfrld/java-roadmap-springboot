package main.com.hexchool.projectmanagement.services;

import main.com.hexchool.projectmanagement.models.Project;
import main.com.hexchool.projectmanagement.repositories.ProjectRepository;
import java.util.List;

public class ProjectService {
    ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public void create(Project project){
        if(project.getId() == null || project.getId() <= 0){
            throw new IllegalArgumentException("Project ID must be a positive integer.");
        }

        if(project.getName() == null || project.getName().isEmpty()){
            throw new IllegalArgumentException("Project Name cannot be null or empty.");
        }
        projectRepository.add(project);
    }

    public List<Project> getAll(){
        return projectRepository.getAll();
    }

    public Project getById(Integer id){
        if(id == null || id <=0){
            throw new IllegalArgumentException("Project ID must be a positive integer.");
        }

        Project project = projectRepository.getById(id);

        if(project == null){
            throw new IllegalArgumentException("Project with ID " + id + " does not exist.");
        }

        return project;
    }
}
