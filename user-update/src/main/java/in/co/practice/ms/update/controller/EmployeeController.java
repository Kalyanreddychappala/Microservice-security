package in.co.practice.ms.update.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.co.practice.ms.update.dto.EmployeeDto;
import in.co.practice.ms.update.exception.NoDataExisted;
import in.co.practice.ms.update.service.EmployeeService;

@RestController
public class EmployeeController {
	
	@Autowired
	private EmployeeService service;
	@PutMapping("/employees/{id}")
	public ResponseEntity<Object> update(@PathVariable int id,@RequestBody EmployeeDto dto) throws NoDataExisted{
		EmployeeDto result=service.update(id, dto);
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(result);
	}
}
