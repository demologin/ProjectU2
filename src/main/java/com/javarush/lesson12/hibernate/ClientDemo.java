package com.javarush.lesson12.hibernate;

import com.javarush.khmelov.config.SessionCreator;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClientDemo {
    public static void main(String[] args) {
        SessionCreator sessionCreator = new SessionCreator();
        Session session = sessionCreator.getSession();
        Transaction transaction = session.beginTransaction();
        try (session) {
            Person person = session.find(Person.class, 1);
            System.out.println(person);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
            e.printStackTrace(System.err);
        }
    }
}
