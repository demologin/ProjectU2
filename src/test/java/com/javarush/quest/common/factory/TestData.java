package com.javarush.quest.common.factory;

import com.javarush.quest.entity.*;
import com.javarush.quest.entity.Game.GameBuilder;
import com.javarush.quest.entity.Quest.QuestBuilder;
import com.javarush.quest.entity.Scene.SceneBuilder;
import com.javarush.quest.entity.User.UserBuilder;
import lombok.experimental.UtilityClass;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * In-memory test data factory implementing the Test Data Builder pattern.
 * <p>
 * Provides pre-configured Lombok builders populated with valid default values without
 * persisting entities to repositories. Used directly in unit tests and serves as a foundation
 * for {@link TestDataFixture} in integration tests.
 */
@UtilityClass
public class TestData {

    public static UserBuilder aUser() {
        return User.builder()
                .login("user-" + generateSuffix())
                .password("password");
    }

    public static SceneBuilder aScene() {
        return Scene.builder()
                .id("scene-" + generateSuffix())
                .text("text")
                .gameState(GameState.PLAYING);
    }

    public static QuestBuilder aQuest() {
        String questId = "quest-" + generateSuffix();
        Scene scene = aScene().questId(questId).build();
        List<Scene> scenes = new ArrayList<>(List.of(scene));

        return Quest.builder()
                .id(questId)
                .name("name")
                .text("text")
                .description("description")
                .startSceneId(scene.getId())
                .scenes(scenes);
    }

    public static GameBuilder aGameFor(User user, Quest quest) {
        return Game.builder()
                .userId(user.getId())
                .questId(quest.getId())
                .currentSceneId(quest.getStartSceneId())
                .gameState(GameState.PLAYING);
    }

    private static String generateSuffix() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
