package com.samvidhan.connect.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.samvidhan.connect.model.Quiz;
import com.samvidhan.connect.repository.QuizRepository;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = "*")
public class QuizController {

    @Autowired
    private QuizRepository quizRepository;

    @GetMapping
    public List<Quiz> getAllQuizQuestions() {
        return quizRepository.findAll();
    }

    @PostMapping
    public Quiz addQuizQuestion(@RequestBody Quiz quiz) {
        return quizRepository.save(quiz);
    }
}