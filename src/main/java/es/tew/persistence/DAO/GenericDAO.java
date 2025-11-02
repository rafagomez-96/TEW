package es.tew.persistence.DAO;

import java.util.List;
import java.util.Optional;

public interface GenericDAO<T>
{
    /* ======================================================================
     *
     *     BASIC CRUD OPERATIONS
     * 
     * ====================================================================== 
    */

    /**
     * Saves the given data object to the database.
     * @param data The data object to be saved.
     */
    public void save(T data);

    /**
     * Updates the given data object in the database.
     * @param data The data object to be updated.
     */
    public void update(T data);

    /**
     * Deletes the given data object from the database.
     * @param data The data object to be deleted.
     */
    public void delete(T data);

    /**
     * Retrieves all data objects from the database.
     * @return A list of all data objects.
     */
    public List<T> getAll();

    /**
     * Retrieves a data object by its ID from the database.
     * @param id The ID of the data object to be retrieved.
     * @return The data object with the specified ID.
     */
    public Optional<T> getById(Object id);
}
