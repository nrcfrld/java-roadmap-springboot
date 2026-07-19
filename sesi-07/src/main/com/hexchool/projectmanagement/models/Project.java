package main.com.hexchool.projectmanagement.models;

// "X is-a Y"
// "Project is a Model"
// "Task is a Model"
// "Motorcycle is a Vehicle"
// "Car is a Vehicle"

public class Project extends Model {
    private String name;

    public Project() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
