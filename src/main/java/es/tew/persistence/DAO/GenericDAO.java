package es.tew.persistence.DAO;

import java.util.List;

public interface GenericDAO<T>
{
    // CRUD operations
    public void save(T data);
    public void update(T data);
    public void delete(T data);
    public List<T> getAll();
}
