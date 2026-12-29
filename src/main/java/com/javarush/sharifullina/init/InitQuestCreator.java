package com.javarush.sharifullina.init;

import com.javarush.sharifullina.entity.Quest;
import com.javarush.sharifullina.exception.AppException;
import com.javarush.sharifullina.service.CreateQuestService;
import com.javarush.sharifullina.service.QuestService;
import com.javarush.sharifullina.utils.PathHelper;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

@Slf4j
public class InitQuestCreator {
    private final  CreateQuestService service;
    private final QuestService questService;

    private static final Pattern QUEST_FILE_PATTERN = Pattern.compile("^quest-(\\d+)\\.txt$");


    public InitQuestCreator(CreateQuestService service, QuestService questService) {
        this.service = service;
        this.questService = questService;
    }

    public void createQuests() {
        List<Path> files = findFiles();
        if (files.isEmpty()) {
            return;
        }
        for (int i = 0; i < files.size(); i++) {
            try {
                Path path = files.get(i);
                String questText = Files.readString(path);
                Quest quest = service.createQuest(questText);

                String fileName = path.getFileName().toString();
                Matcher matcher = QUEST_FILE_PATTERN.matcher(fileName);
                if (matcher.matches()) {
                    Long fileId = Long.parseLong(matcher.group(1));
                    quest.setId(fileId);
                }
                questService.update(quest);

            } catch (IOException e) {
                log.error("Ошибка при чтении файла: {}", files.get(i).getFileName(), e);
                throw new AppException("Ошибка при чтении файла: " + files.get(i).getFileName(),e);
            }
        }
    }

    private List<Path> findFiles() {
        try {
            Path textfiles = PathHelper.getTextFilesPath();

            if (!Files.isDirectory(textfiles)) {
                return Collections.emptyList();
            }

            String regex = "^quest-\\d+\\.txt$";

            try (Stream<Path> stream = Files.list(textfiles)) {
                return stream
                        .filter(Files::isRegularFile)
                        .filter(p -> p.getFileName().toString().matches(regex))
                        .toList();
            }
        } catch (AppException e) {
            log.error("Ошибка при получении пути к файлам квестов", e);
            throw e;
        } catch (IOException e) {
            log.error("Ошибка при нахождении файлов квестов", e);
            throw new AppException("Ошибка при нахождении файлов квестов", e);
        }
    }

}























