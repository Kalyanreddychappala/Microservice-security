package in.co.practice.ms.readall.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.co.practice.ms.readall.dto.EmployeeDto;
import in.co.practice.ms.readall.exception.NoEmployeeDataExisted;
import in.co.practice.ms.readall.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService service;
	@GetMapping("/employees")
	public ResponseEntity<Object> getAll() throws NoEmployeeDataExisted{
		List<EmployeeDto> result=service.getAll();
		return ResponseEntity.status(HttpStatus.OK).body(result);
	}
}
