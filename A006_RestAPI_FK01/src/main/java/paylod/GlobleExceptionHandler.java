package paylod;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobleExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public void ResourceNotFoundExceptionHandler(ResourceNotFoundException e) {
		//e.getMessage();
		APIErr err = new APIErr();
		err.setSuccess(false);
		err.setMassage(e.getMessage());
	}
}
