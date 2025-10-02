package com.Nobara.QuestionService.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Nobara.QuestionService.dao.QuestionDao;
import com.Nobara.QuestionService.model.Question;
import com.Nobara.QuestionService.model.QuestionWrapper;
import com.Nobara.QuestionService.model.Response;

@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> addQuestion(Question question) {
        if (question.getId() != null && questionDao.existsById(question.getId())) {
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
        try {
            questionDao.save(question);
            return new ResponseEntity<>("success", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> updateQuestion(int id, Question question) {
        if (!questionDao.existsById(id)) {
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
        try {
            question.setId(id);
            questionDao.save(question);
            return new ResponseEntity<>("success", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> deleteQuestion(int id) {
        if (!questionDao.existsById(id)) {
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
        try {
            questionDao.deleteById(id);
            return new ResponseEntity<>("success", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("fail", HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, int numQ) {
        try {
            List<Integer> questions = questionDao.findRandomQuestionsByCategory(category, numQ);
            if (questions.size() < numQ) {
                throw new Exception("Not enough questions in the database");
            }
            return new ResponseEntity<>(questions, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsByIds(List<Integer> questionIds) {
        try {
            List<Question> questions = new ArrayList<>();
            for (Integer id : questionIds) {
                questions.add(questionDao.findById(id).get());
            }

            List<QuestionWrapper> questionWrappers = new ArrayList<>();
            for (Question question : questions) {
                QuestionWrapper qw = new QuestionWrapper(
                        question.getId(),
                        question.getQuestionTitle(),
                        question.getOption1(),
                        question.getOption2(),
                        question.getOption3(),
                        question.getOption4());
                questionWrappers.add(qw);
            }
            return new ResponseEntity<>(questionWrappers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Integer> calculateScore(List<Response> responses) {
        try {
            int score = 0;
            for (Response response : responses) {
                Question question = questionDao.findById(response.getQuestionId()).get();
                if (question.getRightAnswer().equals(response.getResponse())) {
                    score++;
                }
            }
            return new ResponseEntity<>(score, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(0, HttpStatus.BAD_REQUEST);
        }
    }
}
