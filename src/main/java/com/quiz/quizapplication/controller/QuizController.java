package com.quiz.quizapplication.controller;

import com.quiz.quizapplication.entity.Question;
import com.quiz.quizapplication.repository.QuestionRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
public class QuizController {

    private final QuestionRepository questionRepository;

    public QuizController(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @GetMapping("/levels")
    public String showLevels() {
        return "levels";
    }

    @GetMapping("/quiz")
    public String showQuiz(@RequestParam(defaultValue = "EASY") String level,
                           Model model) {

        List<Question> questions =
                questionRepository.findByDifficultyIgnoreCase(level);

        model.addAttribute("questions", questions);
        model.addAttribute("level", level);

        return "quiz";
    }

    @PostMapping("/submit")
    public String submitQuiz(@RequestParam Map<String, String> answers,
                             @RequestParam String level,
                             Model model) {

        List<Question> questions =
                questionRepository.findByDifficultyIgnoreCase(level);

        int score = 0;

        for (Question q : questions) {
            String selectedAnswer = answers.get("answers[" + q.getId() + "]");

            if (selectedAnswer != null &&
                selectedAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {
                score++;
            }
        }

        model.addAttribute("score", score);
        model.addAttribute("total", questions.size());
        model.addAttribute("level", level);

        return "result";
    }
}