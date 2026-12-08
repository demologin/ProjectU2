package com.javarush.lesson14;

import com.javarush.khmelov.config.SessionCreator;
import com.javarush.khmelov.entity.Quest;
import com.javarush.khmelov.entity.Question;
import com.javarush.khmelov.entity.User;
import jakarta.persistence.Subgraph;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.graph.GraphSemantic;
import org.hibernate.graph.RootGraph;
import org.hibernate.query.Query;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.fail;

public class PerformanceDemoTest {

    private SessionCreator sessionCreator;
    private Session session;
    private Transaction transaction;

    @BeforeEach
    void setUp() {
        sessionCreator = new SessionCreator();
        session = sessionCreator.getSession();
        transaction = session.beginTransaction();
    }

    @Test
    @DisplayName("N plus 1 problem demo")
    void nPlus1ProblemDemo() {
        Quest quest = session.find(Quest.class, 1L);
        Collection<Question> questions = quest.getQuestions();
        for (Question question : questions) {
            System.out.println(question+" answer count"+question.getAnswers().size());
        }
    }

    @Test
    @DisplayName("Fetch or Batch demo")
    void fetchOrBatchDemo() {
        Quest quest = session.find(Quest.class, 1L);
        for (Question question : quest.getQuestions()) {
            System.out.println(question+" answer count"+question.getAnswers().size());
        }
    }

    @Test
    @DisplayName("HQL join fetch demo")
    void hqlJoinFetchDemo() {

        Query<Question> query = session.createQuery(
                "select q from Question q  join fetch answers"
                 //try with join and without
                , Question.class);
        List<Question> list = query.list();
        for (Question question : list) {
            System.out.println(question+" answer count"+question.getAnswers().size());

        }
    }


    @Test
    @DisplayName("Fetch profile demo")
    void fetchProfileDemo() {
        session.enableFetchProfile(Quest.LAZY_QUESTIONS_AND_JOIN_AUTHOR_FETCH);
        Quest quest = session.find(Quest.class, 1L);
        System.out.println(quest.getAuthor());
        quest.getQuestions().forEach(System.out::println);
    }

    @Test
    @DisplayName("Get Quests With Code Entity Graph")
    void getQuestsWithCodeEntityGraph() {
        Query<Quest> questQuery = session.createQuery("SELECT q from Quest q", Quest.class);
        String hintName = GraphSemantic.FETCH.getJakartaHintName();

        RootGraph<Quest> codeGraph = session.createEntityGraph(Quest.class);
        codeGraph.addAttributeNodes("questions", "author");
        Subgraph<User> userSubgraph = codeGraph.addSubgraph("author", User.class);
        userSubgraph.addAttributeNodes("userInfo");

        questQuery.setHint(hintName, codeGraph);//comment for test
        Collection<Quest> quests = questQuery.list();
        for (Quest quest : quests) {
            System.out.println(quest);
            for (Question question : quest.getQuestions()) {
                System.out.println("\t" + question);
            }
        }
    }

    @AfterEach
    void tearDown() {
        transaction.commit();
        session.close();
        sessionCreator.close();
    }

}
