package com.javarush.quest.repository;

import com.javarush.quest.config.annotation.Component;
import com.javarush.quest.entity.User;
import com.javarush.quest.repository.base.BaseRepository;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class UserRepository extends BaseRepository<User, Long> {
    private final AtomicLong id = new AtomicLong();

    @Override
    protected Long generateId() {
        return id.getAndIncrement();
    }

    /**
     * Finds the first user matching the specified login and password combination.
     *
     * @param login    the user's login name
     * @param password the user's password
     * @return an {@link Optional} containing the matching user, or {@link Optional#empty()}
     * if credentials do not match
     */
    public Optional<User> findFirstBy(String login, String password) {
        return map.values().stream()
                .filter(user -> user.getLogin().equals(login))
                .filter(user -> user.getPassword().equals(password))
                .findFirst();
    }
}
