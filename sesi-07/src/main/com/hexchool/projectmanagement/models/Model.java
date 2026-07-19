package main.com.hexchool.projectmanagement.models;

public abstract class Model {
    private Integer id;
    
    public Model() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
