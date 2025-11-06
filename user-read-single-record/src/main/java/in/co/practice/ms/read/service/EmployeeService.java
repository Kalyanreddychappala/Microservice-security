package in.co.practice.ms.read.service;

import in.co.practice.ms.read.dto.EmployeeDto;
import in.co.practice.ms.read.exception.NoEmployeeExisted;

public interface EmployeeService {
	
	public EmployeeDto get(int empid)throws NoEmployeeExisted;

}
