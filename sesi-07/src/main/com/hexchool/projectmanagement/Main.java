package main.com.hexchool.projectmanagement;
import main.com.hexchool.projectmanagement.models.Project;
import main.com.hexchool.projectmanagement.models.Task;
import main.com.hexchool.projectmanagement.services.ProjectService;
import main.com.hexchool.projectmanagement.repositories.ProjectRepository;
import main.com.hexchool.projectmanagement.services.TaskService;
import main.com.hexchool.projectmanagement.repositories.TaskRepository;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int menu = 0;
        Scanner scanner = new Scanner(System.in);
        ProjectService projectService = new ProjectService(new ProjectRepository());
        TaskService taskService = new TaskService(new TaskRepository());

        System.out.println("Welcome to the Project Management System!");

        while(menu != 6){
            switch(menu){
                case 1:
                    try{
                        Project project = new Project();

                        System.out.println("Create Project");
                        System.out.print("Enter Project ID: ");
                        project.setId(scanner.nextInt());

                        System.out.print("Enter Project Name: ");
                        scanner.nextLine(); // Consume the newline character
                        project.setName(scanner.nextLine());

                        
                        projectService.create(project);

                        System.out.println("Project created successfully!");
                    }catch(IllegalArgumentException e){
                        System.out.println("Error: " + e.getMessage());
                    }
                    
                    break;
                case 2:
                    System.out.println("List Projects");
                    // ID: 1, Name: Project A
                    List<Project> projects = projectService.getAll();

                    for(Project project : projects){
                        System.out.println("ID: " + project.getId() + ", Name: " + project.getName());
                    }

                    scanner.nextLine();
                    scanner.nextLine();
                    break;
                case 3:
                    try{
                        Task task = new Task();

                        System.out.println("Create Task");
                        // ID, Title, Status, Project ID
                        System.out.print("Enter Task ID: ");
                        task.setId(scanner.nextInt());
                        scanner.nextLine(); // Consume the newline character

                        System.out.print("Task Title: ");
                        task.setTitle(scanner.nextLine());

                        System.out.print("Task Status: ");
                        task.setStatus(scanner.nextLine());

                        // Get all projects and display them for selection
                        List<Project> allProjects = projectService.getAll();

                        // Display available projects for selection
                        System.out.println("Available Projects:");
                        for(Project project : allProjects){
                            System.out.println("ID: " + project.getId() + ", Name: " + project.getName());
                        }

                        System.out.print("Choose Project ID: "); // 1, 2, 3
                        Integer projectId = scanner.nextInt();

                        // Validate the selected project ID
                        Project project = projectService.getById(projectId);
                        
                        task.setProject(project);

                        // Add the task to the repository
                        taskService.add(task);

                        System.out.println("Task created successfully!");

                        scanner.nextLine();
                        scanner.nextLine();


                    }catch(Exception e){
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("List Tasks");
                    // ID: 1, Title: Task A, Status: TODO, Project: Project A
                    List<Task> tasks = taskService.getAll();

                    for(Task task : tasks){
                        System.out.println(
                            "ID: " + task.getId() +
                            ", Title: " + task.getTitle() +
                            ", Status: " + task.getStatus() +
                            ", Project: " + task.getProject().getName());
                    }

                    scanner.nextLine();
                    scanner.nextLine();

                    break;
                case 5:
                    System.out.println("Display Tasks by Project");

                    // Get all projects and display them for selection
                    List<Project> allProjects = projectService.getAll();
                    for(Project project : allProjects){
                        System.out.println("ID: " + project.getId() + ", Name: " + project.getName());
                    }

                    System.out.print("Enter Project ID: ");
                    Integer projectId = scanner.nextInt();

                    // Get tasks by project ID
                    List<Task> projectTasks = taskService.getTasksByProjectId(projectId);
                    

                    if(projectTasks.isEmpty()){
                        System.out.print("No Tasks Found for this projects");
                    }else{
                        for(Task task : projectTasks){
                            System.out.println(
                                "ID: " + task.getId() +
                                ", Title: " + task.getTitle() +
                                ", Status: " + task.getStatus() +
                                ", Project: " + task.getProject().getName());
                        }
                    }

                    scanner.nextLine();
                    scanner.nextLine();

                    break;  
                case 6:
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                
            }

            System.out.println("Daftar Menu :");
            System.out.println("1. Create Project");
            System.out.println("2. View Projects");
            System.out.println("3. Create Task");
            System.out.println("4. View Tasks");
            System.out.println("5. View Tasks By Project");
            System.out.println("6. Exit");
            System.out.print("Pilih Menu : ");
            menu = scanner.nextInt();
        }
    }
}