package com.vinay.quiz_service.dao;


import com.vinay.quiz_service.model.Quiz;
import org.aspectj.weaver.patterns.TypePatternQuestions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.List;
public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
