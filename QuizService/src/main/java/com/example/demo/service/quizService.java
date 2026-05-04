package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.QuizDTO;
import com.example.demo.model.Quiz;

public interface quizService  {

	public QuizDTO create(QuizDTO quiz);
	public List<QuizDTO> list();
	public QuizDTO retrive (int id);
	public QuizDTO update(QuizDTO quiz, int id);
	public QuizDTO destroy(int id);
	
}
