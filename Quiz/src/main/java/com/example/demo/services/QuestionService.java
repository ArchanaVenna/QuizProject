package com.example.demo.services;

import java.util.List;

import com.example.demo.entities.Question;

public interface QuestionService {

	Question save(Question question);



//	 Question getQuestionById(Long id) ;



	 List<Question> findAllQuestion();



	 Question getQuestionById(Long id);



	 Question updateQuestionById(Long id, Question question);



	 void deletQuestion(Long id);
		
		
	


}
