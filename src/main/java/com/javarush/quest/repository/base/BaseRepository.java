package com.javarush.quest.repository.base;

import com.javarush.quest.entity.Entity;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Provides an in-memory, thread-safe {@link ConcurrentHashMap} implementation of {@link Repository}.
 * <p>
 * Because entities are stored directly by reference in heap memory rather than serialized to an
 * external database, mutations made to managed entity instances are immediately reflected in the
 * repository without requiring an explicit {@link #save(Entity)} call.
 *
 * @param <T>  the entity type managed by this repository
 * @param <ID> the type of the entity's unique identifier
 */
public abstract class BaseRepository<T extends Entity<ID>, ID> implements Repository<T, ID> {
    protected final Map<ID, T> map = new ConcurrentHashMap<>();

    protected abstract ID generateId();

    @Override
    public Optional<T> findById(ID id) {
        return Optional.ofNullable(map.get(id));
    }

    @Override
    public Collection<T> findAll() {
        return map.values();
    }

    @Override
    public T save(T entity) {
        if (entity.getId() == null) {
            entity.setId(generateId());
        }
        map.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void delete(T entity) {
        map.remove(entity.getId());
    }
}
