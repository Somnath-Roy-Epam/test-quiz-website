package com.training.quiz.controller;

import com.training.quiz.model.QuizResult;
import com.training.quiz.service.QuizService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping("/")
    public String showQuiz(Model model) {
        model.addAttribute("questions", quizService.getQuestions());
        return "quiz";
    }

    @PostMapping("/submit")
    public String submitQuiz(@RequestParam Map<String, String> formParams, Model model) {
        QuizResult result = quizService.evaluate(formParams);
        model.addAttribute("result", result);
        return "result";
    }
}
