package com.javarush.lesson12.shmibernate;

import com.javarush.khmelov.repository.Repository;

import java.util.Collection;

public class DevDemoClient {
    public static void main(String[] args) {
        Repository<Developer> repo = PostgresRepository.get(Developer.class);
        Developer developer = Developer.builder()
                .name("test" + System.currentTimeMillis() % 100)
                .email("test@email.com")
                .age(22)
                .phoneNumber("123456789")
                .salary(10050.00)
                .build();
        repo.create(developer);
        Collection<Developer> all = repo.getAll();
        for (Developer dev : all) {
            System.out.println(dev);
        }
        Developer dev1 = repo.get(1L);
        System.out.println(dev1);
        developer.setName("dev1");
        repo.update(developer);
        Developer lastDev = repo.get(developer.getId());
        System.out.println(lastDev);
        repo.delete(lastDev);

    }
}
