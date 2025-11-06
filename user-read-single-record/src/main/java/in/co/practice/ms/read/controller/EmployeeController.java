package in.co.practice.ms.read.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import in.co.practice.ms.read.dto.EmployeeDto;
import in.co.practice.ms.read.exception.NoEmployeeExisted;
import in.co.practice.ms.read.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService service;
	
	@GetMapping("/employees/{empid}")
	public ResponseEntity<Object> get(@PathVariable int empid) throws NoEmployeeExisted{
		EmployeeDto result=service.get(empid);
		return ResponseEntity.status(HttpStatus.OK).body(result);
		
		
	}
}
