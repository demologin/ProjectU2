package com.javarush.quest.common.factory;

import com.javarush.quest.config.ApplicationContext;
import com.javarush.quest.entity.Game;
import com.javarush.quest.entity.Game.GameBuilder;
import com.javarush.quest.entity.Quest;
import com.javarush.quest.entity.Quest.QuestBuilder;
import com.javarush.quest.entity.User;
import com.javarush.quest.entity.User.UserBuilder;
import com.javarush.quest.repository.GameRepository;
import com.javarush.quest.repository.QuestRepository;
import com.javarush.quest.repository.SceneRepository;
import com.javarush.quest.repository.UserRepository;

import java.util.function.Consumer;

/**
 * Persistent test fixture for setting up initial database state in integration tests.
 * <p>
 * Creates entities based on {@link TestData} templates, applies custom configurations via
 * {@link java.util.function.Consumer}, and persists them into in-memory repositories while
 * maintaining relational consistency.
 */
public class TestDataFixture {
    private final GameRepository gameRepository;
    private final QuestRepository questRepository;
    private final SceneRepository sceneRepository;
    private final UserRepository userRepository;

    public TestDataFixture(ApplicationContext context) {
        gameRepository = context.getBean(GameRepository.class);
        questRepository = context.getBean(QuestRepository.class);
        sceneRepository = context.getBean(SceneRepository.class);
        userRepository = context.getBean(UserRepository.class);
    }

    public User givenUser() {
        return givenUser(customizer -> {});
    }

    public User givenUser(Consumer<UserBuilder> customizer) {
        UserBuilder builder = TestData.aUser();
        customizer.accept(builder);
        User user = builder.build();
        return userRepository.save(user);
    }

    public Quest givenQuest() {
        return givenQuest(customizer -> {});
    }

    public Quest givenQuest(Consumer<QuestBuilder> customizer) {
        QuestBuilder builder = TestData.aQuest();
        customizer.accept(builder);
        Quest quest = builder.build();

        quest.getScenes().forEach(scene -> {
            scene.setQuestId(quest.getId());
            sceneRepository.save(scene);
        });
        return questRepository.save(quest);
    }

    public Game givenGameFor(User user, Quest quest) {
        return givenGameFor(user, quest, customizer -> {});
    }

    public Game givenGameFor(User user, Quest quest, Consumer<GameBuilder> customizer) {
        GameBuilder builder = TestData.aGameFor(user, quest);
        customizer.accept(builder);
        Game game = builder.build();

        game = gameRepository.save(game);
        user.getGames().add(game);
        return game;
    }
}
