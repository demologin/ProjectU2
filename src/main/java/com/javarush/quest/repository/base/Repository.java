package com.javarush.quest.repository.base;

import java.util.Collection;
import java.util.Optional;

/**
 * Defines generic CRUD persistence operations for domain entities.
 *
 * @param <T>  the entity type managed by this repository
 * @param <ID> the type of the entity's unique identifier
 */
public interface Repository<T, ID> {

    /**
     * Retrieves an entity by its unique identifier.
     *
     * @param id the unique identifier of the entity
     * @return an {@link Optional} containing the found entity, or {@link Optional#empty()} if not found
     */
    Optional<T> findById(ID id);

    /**
     * Retrieves all entities stored in this repository.
     *
     * @return a collection of all stored entities, or an empty collection if the repository is empty
     */
    Collection<T> findAll();

    /**
     * Persists the given entity, assigning a new identifier if none is present.
     *
     * @param entity the entity to save
     * @return the persisted entity with its identifier populated
     */
    T save(T entity);

    /**
     * Removes the given entity from the repository.
     *
     * @param entity the entity to delete
     */
    void delete(T entity);
}
