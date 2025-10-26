package es.tew.business.Interfaces;

import java.util.List;
import java.util.Optional;

public interface GenericService<T>
{
    /* =======================================================================
     *  
     *  VALIDATION METHODS
     * 
     */

    /**
     * Verifies the integrity and validity of the data before performing any operation.
     * @param data
     * @return
     */
    public Optional<T> verify(T data);

    /**
     * Checks if the given data already exists in the system.
     * @param data 
     * @return true if the data exists, false otherwise.
     */
    public boolean exists(T data);

    /* =======================================================================
     *  
     *  CRUD OPERATIONS
     * 
     */

    /**
     * Saves the given data to the system.
     * @param data
     */
    public void save(T data);

    /**
     * Updates the given data in the system.
     * @param data
     */
    public void update(T data);

    /**
     * Deletes the given data from the system.
     * @param data
     */
    public void delete(T data);

    /**
     * Retrieves all data of type T from the system.
     * @return List of all T data.
     */
    public List<T> getAll();
}
