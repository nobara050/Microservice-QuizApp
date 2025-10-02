package com.Nobara.QuestionService.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Nobara.QuestionService.model.Question;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
     List<Question> findByCategory(String category);

     @Query(value = "SELECT question.id FROM question WHERE category = :category ORDER BY NEWID() OFFSET 0 ROWS FETCH NEXT :numQ ROWS ONLY", nativeQuery = true)
     List<Integer> findRandomQuestionsByCategory(
               @Param("category") String category,
               @Param("numQ") int numQ);
}