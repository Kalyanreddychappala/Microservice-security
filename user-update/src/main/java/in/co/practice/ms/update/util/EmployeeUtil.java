package in.co.practice.ms.update.util;

import in.co.practice.ms.update.dto.EmployeeDto;
import in.co.practice.ms.update.entity.Employee;

public class EmployeeUtil {
	
	public static Employee ConvertToEntity(EmployeeDto dto) {
		Employee emp=new Employee(dto.getId(),dto.getName(),dto.getAge(),dto.getQualification());
		return emp;
	}
	
	public static EmployeeDto convertToDto(Employee emp) {
		return new EmployeeDto(emp.getId(),emp.getName(),emp.getAge(),emp.getQualification());
	}

}
