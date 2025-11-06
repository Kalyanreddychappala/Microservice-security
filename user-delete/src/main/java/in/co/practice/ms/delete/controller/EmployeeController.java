package in.co.practice.ms.delete.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import in.co.practice.ms.delete.exception.NoDataExisted;
import in.co.practice.ms.delete.service.EmployeeService;

@RestController
public class EmployeeController {
	@Autowired
	private EmployeeService service;
	@DeleteMapping("employees/{id}")
	public ResponseEntity<Object> delete(@PathVariable int id) throws NoDataExisted{
		service.delete(id);
		
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Employee Deleted successfully");
	}
}
