package com.quiz.quizapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.quiz.quizapplication.entity.Question;
import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByDifficultyIgnoreCase(String difficulty);

}