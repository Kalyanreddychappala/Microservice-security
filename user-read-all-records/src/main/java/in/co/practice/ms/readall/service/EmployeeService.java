package in.co.practice.ms.readall.service;

import java.util.List;

import in.co.practice.ms.readall.dto.EmployeeDto;
import in.co.practice.ms.readall.exception.NoEmployeeDataExisted;

public interface EmployeeService {
	
	public List<EmployeeDto> getAll()throws NoEmployeeDataExisted;

}
