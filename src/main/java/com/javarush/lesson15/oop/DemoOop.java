package com.javarush.lesson15.oop;

import com.javarush.lesson15.oop.model.BaseParent;
import com.javarush.lesson15.oop.model.Customer;
import com.javarush.lesson15.oop.model.Seller;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DemoOop {
    public static void main(String[] args) {
        Session session = OopSessionFactory.INSTANCE.open();
        Transaction transaction = session.beginTransaction();
        try (session) {
            BaseParent baseParent = BaseParent
                    .builder()
                    .email("test@mail.ru")
                    .password("password")
                    .build();
            session.persist(baseParent);
            Customer customer = Customer.builder()
                    .email("cust@mail.com")
                    .password("cust")
                    .amount(123D)
                    .build();
            session.persist(customer);
            Seller seller = Seller.builder()
                    .email("seller@test.com")
                    .password("seller")
                    .total(100500D)
                    .build();
            session.persist(seller);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
            e.printStackTrace(System.out);
        }
    }
}
