package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.QuizDTO;
import com.example.demo.model.Quiz;
import com.example.demo.repo.QuizRepo;
import com.example.demo.service.quizService;

@Service
public class quizServiceImpl implements quizService {


	@Autowired
	QuizRepo repo;
	
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	QuizDTO dto;
	
	  @Override
	    public QuizDTO create(QuizDTO quiz) {
	        Quiz entity = mapper.map(quiz, Quiz.class);
	        Quiz saved = repo.save(entity);
	        return mapper.map(saved, QuizDTO.class);
	    }

	    @Override
	    public List<QuizDTO> list() {
	        List<Quiz> all = repo.findAll();

	        return all.stream()
	                .map(q -> mapper.map(q, QuizDTO.class))
	                .collect(Collectors.toList());
	    }

	    @Override
	    public QuizDTO retrive(int id) {
	        Quiz quiz = repo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));

	        return mapper.map(quiz, QuizDTO.class);
	    }

	    @Override
	    public QuizDTO update(QuizDTO quizDTO, int id) {
	        Quiz quiz = repo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));

	        // only name update (kyunki sirf name hai)
	        quiz.setName(quizDTO.getName());

	        Quiz updated = repo.save(quiz);

	        return mapper.map(updated, QuizDTO.class);
	    }

	    @Override
	    public QuizDTO destroy(int id) {
	        Quiz quiz = repo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));

	        repo.delete(quiz);

	        return mapper.map(quiz, QuizDTO.class);
	    }
	}
