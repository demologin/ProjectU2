package com.javarush.quest.repository;

import com.javarush.quest.config.annotation.Component;
import com.javarush.quest.entity.Game;
import com.javarush.quest.entity.GameState;
import com.javarush.quest.repository.base.BaseRepository;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class GameRepository extends BaseRepository<Game, Long> {
    private final AtomicLong id = new AtomicLong();

    @Override
    protected Long generateId() {
        return id.getAndIncrement();
    }

    /**
     * Finds the first game session matching the specified user, quest, and game state.
     *
     * @param userId    the unique identifier of the user
     * @param questId   the unique identifier of the quest
     * @param gameState the desired state of the game session
     * @return an {@link Optional} containing the matching game, or {@link Optional#empty()}
     * if none matches
     */
    public Optional<Game> findFirstBy(Long userId, String questId, GameState gameState) {
        return map.values().stream()
                .filter(game -> game.getUserId().equals(userId))
                .filter(game -> game.getQuestId().equals(questId))
                .filter(game -> game.getGameState() == gameState)
                .findFirst();
    }

    /**
     * Retrieves all game sessions belonging to a user whose state differs from the specified
     * excluded state.
     *
     * @param userId    the unique identifier of the user
     * @param gameState the game state to exclude from results
     * @return a collection of matching games, or an empty collection if none match
     */
    public Collection<Game> findAllWithoutState(Long userId, GameState gameState) {
        return map.values().stream()
                .filter(game -> game.getUserId().equals(userId))
                .filter(game -> game.getGameState() != gameState)
                .toList();
    }
}
