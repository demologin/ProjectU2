package com.javarush.lesson13;

import com.javarush.khmelov.config.Config;
import com.javarush.khmelov.config.LiqubaseInit;
import com.javarush.khmelov.config.SessionCreator;
import com.javarush.khmelov.repository.AnswerRepository;
import com.javarush.khmelov.repository.QuestRepository;
import com.javarush.khmelov.repository.QuestionRepository;
import com.javarush.khmelov.repository.UserRepository;
import com.javarush.khmelov.service.QuestService;
import com.javarush.khmelov.service.UserService;
import org.hibernate.Session;

import java.lang.reflect.Proxy;

public class AssociationDemo {

    public static void main(String[] args) {

    }

    static {
        //stupid init (like tomcat without NanoSpring)
        SessionCreator sessionCreator = magicSessionCreator();
        try (sessionCreator) {
            UserRepository userRepository = new UserRepository(sessionCreator);
            QuestRepository questRepository = new QuestRepository(sessionCreator);
            QuestionRepository questionRepository = new QuestionRepository(sessionCreator);
            AnswerRepository answerRepository = new AnswerRepository(sessionCreator);
            UserService userService = new UserService(userRepository);
            QuestService questService = new QuestService(userRepository, questRepository, questionRepository, answerRepository);
            Config config = new Config(userService, questService, new LiqubaseInit());
            config.fillEmptyRepository();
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
