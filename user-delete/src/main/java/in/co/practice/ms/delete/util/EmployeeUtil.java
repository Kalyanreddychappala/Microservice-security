package in.co.practice.ms.delete.util;

import org.springframework.beans.BeanUtils;

import in.co.practice.ms.delete.dto.EmployeeDto;
import in.co.practice.ms.delete.entity.Employee;

public class EmployeeUtil {
	
	public static Employee convertToEntity(EmployeeDto dto) {
		Employee emp=new Employee();
		BeanUtils.copyProperties(dto, emp);
		return emp;
	}
	
	public static EmployeeDto convertToDto(Employee emp) {
		EmployeeDto dto=new EmployeeDto();
		BeanUtils.copyProperties(emp, dto);
		return dto;
	}

}
