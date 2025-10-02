package com.Nobara.QuizService.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.Nobara.QuizService.model.QuestionWrapper;
import com.Nobara.QuizService.model.Response;

@FeignClient(name = "QUESTIONSERVICE")
public interface QuizInterface {
        @GetMapping("question/generateQuiz")
        public ResponseEntity<List<Integer>> getQuestionsForQuiz(
                        @RequestParam String category,
                        @RequestParam int numQ);

        @PostMapping("question/getQuestionsByIds")
        public ResponseEntity<List<QuestionWrapper>> getQuestionsByIds(
                        @RequestBody List<Integer> questionIds);

        @PostMapping("question/calculateScore")
        public ResponseEntity<Integer> calculateScore(
                        @RequestBody List<Response> responses);
}