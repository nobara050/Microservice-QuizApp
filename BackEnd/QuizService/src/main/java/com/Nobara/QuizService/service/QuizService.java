package com.Nobara.QuizService.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Nobara.QuizService.dao.QuizDao;
import com.Nobara.QuizService.feign.QuizInterface;
import com.Nobara.QuizService.model.QuestionWrapper;
import com.Nobara.QuizService.model.Quiz;
import com.Nobara.QuizService.model.Response;

@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;

    @Autowired
    QuizInterface quizInterface;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        try {
            if (numQ < 1)
                return new ResponseEntity<>("Number of questions must be at least 1", HttpStatus.BAD_REQUEST);
            if (title == null || title.isEmpty())
                return new ResponseEntity<>("Title cannot be empty", HttpStatus.BAD_REQUEST);
            if (category == null || category.isEmpty())
                return new ResponseEntity<>("Category cannot be empty", HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("Invalid input", HttpStatus.BAD_REQUEST);
        }
        try {
            List<Integer> questionIds = quizInterface.getQuestionsForQuiz(category, numQ).getBody();
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestionIds(questionIds);
            quizDao.save(quiz);
            return new ResponseEntity<>("Success", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Fail", HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizById(int id) {
        try {
            Optional<Quiz> quizOpt = quizDao.findById(id);
            if (quizOpt.isEmpty())
                return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

            Quiz quiz = quizOpt.get();
            List<Integer> questionIds = quiz.getQuestionIds();
            List<QuestionWrapper> questions = quizInterface.getQuestionsByIds(questionIds).getBody();

            return new ResponseEntity<>(questions, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> deleteQuizById(int id) {
        try {
            quizDao.deleteById(id);
            return new ResponseEntity<>("success", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
        ResponseEntity<Integer> score = quizInterface.calculateScore(responses);
        return score;
    }
}
