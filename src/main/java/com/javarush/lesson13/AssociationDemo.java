package com.javarush.lesson13;

import com.javarush.khmelov.config.ApplicationProperties;
import com.javarush.khmelov.config.Config;
import com.javarush.khmelov.config.LiqubaseInit;
import com.javarush.khmelov.config.SessionCreator;
import com.javarush.khmelov.entity.Quest;
import com.javarush.khmelov.entity.User;
import com.javarush.khmelov.entity.UserInfo;
import com.javarush.khmelov.mapping.Dto;
import com.javarush.khmelov.mapping.DtoImpl;
import com.javarush.khmelov.repository.AnswerRepository;
import com.javarush.khmelov.repository.QuestRepository;
import com.javarush.khmelov.repository.QuestionRepository;
import com.javarush.khmelov.repository.UserRepository;
import com.javarush.khmelov.service.QuestService;
import com.javarush.khmelov.service.UserService;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.mapstruct.factory.Mappers;

import java.lang.reflect.Proxy;
import java.util.Collection;

public class AssociationDemo {

    public static void main(String[] args) {
        SessionCreator sessionCreator = new SessionCreator();
        Session session = sessionCreator.getSession();
        Transaction transaction = session.beginTransaction();
        try (session; sessionCreator) {
            String line = "=".repeat(40);
            line = line + " %s " + line + "\n";
            System.out.printf(line, "MANY TO ONE");
            Quest quest = session.get(Quest.class, 1L);
            System.out.println(quest);
            User author = quest.getAuthor();
            System.out.println(author);

            System.out.printf(line, "ONE TO MANY");
            quest.getQuestions().forEach(System.out::println);
            User user = session.get(User.class, 1L);
            System.out.println(user);
            Collection<Quest> quests = user.getQuests();
            int size = quests.size();
            System.out.println("Quest size=" + size);

            System.out.printf(line, "ONE TO ONE");
            UserInfo userInfo = user.getUserInfo();
            System.out.println(userInfo);
            userInfo.setAddress("new Carl's address t="+System.currentTimeMillis());

            //todo add MANY TO MANY
            System.out.printf(line, "MANY TO MANY");
            Collection<Quest> questsInGame = user.getQuestsInGame();
            System.out.println("Many to Many, User play Quests (In Game)=" + questsInGame);
            Collection<User> users = quest.getUsers();
            System.out.println("Many to Many, Quest Players (In Game)=" + users);


            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
            e.printStackTrace(System.out);
        }
    }

    static {
        //stupid init (like tomcat without NanoSpring)
        SessionCreator sessionCreator = magicSessionCreator();
        try (sessionCreator) {
            UserRepository userRepository = new UserRepository(sessionCreator);
            QuestRepository questRepository = new QuestRepository(sessionCreator);
            QuestionRepository questionRepository = new QuestionRepository(sessionCreator);
            AnswerRepository answerRepository = new AnswerRepository(sessionCreator);
            Dto dto = Mappers.getMapper(Dto.class);
            UserService userService = new UserService(userRepository, dto);
            QuestService questService = new QuestService(userRepository, questRepository, questionRepository, answerRepository, dto);
            ApplicationProperties applicationProperties = new ApplicationProperties();
            LiqubaseInit liqubaseInit = new LiqubaseInit(applicationProperties);
            Config config = new Config(userService, questService, liqubaseInit);
            config.fillEmptyRepository();
            sessionCreator.getSession().close();
        }
    }

    private static SessionCreator magicSessionCreator() {
        //stupid Transactional Mode
        return new SessionCreator() {
            private Session magicSession;
            private Session session;

            @Override
            public void close() {
                session.close();
                super.close();
            }

            @Override
            public synchronized Session getSession() {
                if (magicSession == null) {
                    session = super.getSession();
                    magicSession = (Session) Proxy.newProxyInstance(
                            Session.class.getClassLoader(),
                            new Class[]{Session.class},
                            (proxy, method, args) -> {
                                if (!method.getName().equals("close")) {
                                    return method.invoke(session, args);
                                } else {
                                    System.out.println("Skip Method Close" + method.getName() + " not implemented");
                                    return null;
                                }
                            });
                }
                return magicSession;
            }
        };
    }
}
