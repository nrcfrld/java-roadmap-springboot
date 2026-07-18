package main.java.com.hexchool.projectmanagement.repositories;

public interface ICrudRepository {
    public void create(Object obj);
    public Object read(Integer id);
    public void update(Integer id, Object obj);
    public void delete(Integer id);
}
