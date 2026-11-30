package com.javarush.quest.entity;

import com.javarush.quest.repository.base.Repository;

/**
 * Represents a domain object with a unique identifier that can be managed by a {@link Repository}.
 *
 * @param <ID> the type of the entity's unique identifier
 */
public interface Entity<ID> {

    ID getId();

    void setId(ID id);
}
