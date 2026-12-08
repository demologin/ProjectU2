package com.javarush.khmelov.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.util.ArrayList;
import java.util.Collection;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"questions", "author", "users", "text"})
public class Quest implements AbstractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String text;

    @Fetch(FetchMode.JOIN)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "users_id")
    private User author;

    @Column(name = "start_question_id")
    private Long startQuestionId;

    @Fetch(FetchMode.SUBSELECT)
    @OneToMany(mappedBy = "questId")
    private final Collection<Question> questions = new ArrayList<>();

    @ManyToMany(mappedBy = "questsInGame")
    private Collection<User> users;

}
