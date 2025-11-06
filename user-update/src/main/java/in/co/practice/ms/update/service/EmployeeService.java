package in.co.practice.ms.update.service;

import in.co.practice.ms.update.dto.EmployeeDto;
import in.co.practice.ms.update.exception.NoDataExisted;

public interface EmployeeService {
	
	public EmployeeDto update(int id,EmployeeDto dto)throws NoDataExisted;

}
