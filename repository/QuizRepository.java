package com.samvidhan.connect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.samvidhan.connect.model.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
}