package com.javarush.sharifullina.cmd;

import com.javarush.sharifullina.entity.Quest;
import com.javarush.sharifullina.exception.CreateGameException;
import com.javarush.sharifullina.service.CreateQuestService;
import com.javarush.sharifullina.service.QuestService;
import com.javarush.sharifullina.utils.Go;
import com.javarush.sharifullina.utils.HelperRequest;
import com.javarush.sharifullina.utils.PathHelper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Slf4j
public class CreateQuest implements Command {
    private final CreateQuestService createQuestService;
    private final QuestService questService;

    public CreateQuest(CreateQuestService createQuestService, QuestService questService) {
        this.createQuestService = createQuestService;
        this.questService = questService;
    }
    @Override
    public String doPost(HttpServletRequest request) {
        String questText = request.getParameter("new-quest-text");
        try {
            Quest quest = createQuestService.createQuest(questText);
            questService.create(quest);
            writeTextInFile(questText, quest.getId());
            return "redirect:" + Go.HOME;
        } catch (CreateGameException e) {
            return handleCreationError(request, questText, e.getMessage(), e);
        } catch (IOException e) {
            return handleCreationError(request, questText, "Что-то пошло не так, не смогли сохранить текст квеста", e);
        }
    }

    private String handleCreationError(HttpServletRequest request, String questText, String userMessage, Exception e) {
        HelperRequest.setError(request, userMessage);
        log.error(userMessage, e);
        request.getSession().setAttribute("savedQuestText", questText);
        return "redirect:" + getView();
    }


    private void writeTextInFile(String questText, Long id) throws IOException {
        Path targetDir = PathHelper.getTextFilesPath();
        if (Files.notExists(targetDir)) {
            Files.createDirectories(targetDir);
        }
        Path fileToSave = targetDir.resolve("quest-" + id + ".txt");
        Files.writeString(fileToSave, questText, java.nio.charset.StandardCharsets.UTF_8);
    }
}
