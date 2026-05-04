package com.example.demo.paylod;

import java.util.HashMap;
import java.util.Map;

import com.example.demo.A005SpringBootRestApiApplication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobleExceptionHandler {

    private Object object;
	private final A005SpringBootRestApiApplication a005SpringBootRestApiApplication;

    GlobleExceptionHandler(A005SpringBootRestApiApplication a005SpringBootRestApiApplication) {
        this.a005SpringBootRestApiApplication = a005SpringBootRestApiApplication;
    }

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<APIErr>ResourceNotFoundExceptionHandler(ResourceNotFoundException e){
		
		APIErr err = new APIErr();
		err.setSuccess(false);
		err.setMessage(e.getMessage());
		return new ResponseEntity<>(err,HttpStatus.NOT_FOUND);
		
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException e) {
		Map<String, String> errors = new HashMap<>();
	e.getBindingResult().getFieldErrors().forEach((err)->{
		
		String field = err.getField();
		String message= err.getDefaultMessage();
		errors.put(field, message);
		
		
	});
	
	return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
	}
}
