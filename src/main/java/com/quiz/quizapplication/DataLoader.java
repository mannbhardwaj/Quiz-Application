package com.quiz.quizapplication;

import com.quiz.quizapplication.entity.Question;
import com.quiz.quizapplication.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final QuestionRepository repository;

    public DataLoader(QuestionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        if (repository.count() == 0) {

            String[][] data = {
                {"Which language is used for Android development?", "Python", "Java", "PHP", "HTML", "B"},
                {"What does HTML stand for?", "Hyper Text Markup Language", "High Text Machine Language", "Hyper Tool Multi Language", "Home Text Markup Language", "A"},
                {"Which database are we using?", "MongoDB", "Oracle", "MySQL", "Firebase", "C"},
                {"Which keyword is used to inherit a class in Java?", "implements", "extends", "inherits", "import", "B"},
                {"Which company developed Java?", "Microsoft", "Google", "Apple", "Sun Microsystems", "D"}
            };

            for (String[] d : data) {
                Question q = new Question();
                q.setQuestion(d[0]);
                q.setOptionA(d[1]);
                q.setOptionB(d[2]);
                q.setOptionC(d[3]);
                q.setOptionD(d[4]);
                q.setCorrectAnswer(d[5]);

                repository.save(q);
            }

            System.out.println("5 Quiz Questions Added Successfully!");
        }
    }
}