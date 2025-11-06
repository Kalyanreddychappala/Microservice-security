package in.co.practice.ms.readall.exception.handle;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import in.co.practice.ms.readall.exception.NoEmployeeDataExisted;

@ControllerAdvice
public class GlobalException {
	@ExceptionHandler(exception= {NoEmployeeDataExisted.class})
	@ResponseStatus(code= HttpStatus.BAD_REQUEST)
	public ResponseEntity<Object> getException(Exception e){
		Map<String, String> error=new HashMap<>();
		error.put("message", e.getMessage());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

}
