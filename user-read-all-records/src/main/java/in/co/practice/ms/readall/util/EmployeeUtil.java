package in.co.practice.ms.readall.util;

import in.co.practice.ms.readall.dto.EmployeeDto;
import in.co.practice.ms.readall.entity.Employee;

public class EmployeeUtil {
	
	public static Employee convertToEntity(EmployeeDto dto) {
		Employee emp=new Employee();
		emp.setId(dto.getId());
		emp.setName(dto.getName());
		emp.setAge(dto.getAge());
		emp.setQualification(dto.getQualification());
		return emp;
	}
	
	public static EmployeeDto convertToDto(Employee emp) {
		EmployeeDto dto=new EmployeeDto();
		dto.setId(emp.getId());
		dto.setName(emp.getName());
		dto.setAge(emp.getAge());
		dto.setQualification(emp.getQualification());
		return dto;
	}

}
