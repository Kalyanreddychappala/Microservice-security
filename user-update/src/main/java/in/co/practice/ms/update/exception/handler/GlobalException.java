package in.co.practice.ms.update.exception.handler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import in.co.practice.ms.update.exception.NoDataExisted;

@ControllerAdvice
public class GlobalException {
	
	@ExceptionHandler(exception= {NoDataExisted.class})
	@ResponseStatus(code=HttpStatus.BAD_REQUEST)
	public ResponseEntity<Object> getException(Exception e){
		Map<String, String> error=new HashMap<>();
		error.put("message", e.getMessage());
		return ResponseEntity.badRequest().body(error);
	}
}
