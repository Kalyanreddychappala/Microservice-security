package in.co.practice.ms.delete.service;

import in.co.practice.ms.delete.exception.NoDataExisted;

public interface EmployeeService {
	
	public void delete(int id)throws NoDataExisted;

}
