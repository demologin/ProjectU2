package com.javarush.lesson15.ehcache;

import com.javarush.khmelov.entity.Answer;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.fail;

public class EhcacheDemo {

    @Test
    @DisplayName("Get 20 Answers with cache L2")
    void get20AnswersWithCacheL2() {
        for (int i = 0; i < 20; i++) {
            Session session = EhcacheSessionFactory.INSTANCE.open();
            Transaction transaction = session.beginTransaction();
            try (session) {
                Answer answer = session.find(Answer.class, 1L);
                System.out.println(answer);
                transaction.commit();
            } catch (Exception e) {
                transaction.rollback();
                fail(e.getMessage());
            }
        }
    }

}
