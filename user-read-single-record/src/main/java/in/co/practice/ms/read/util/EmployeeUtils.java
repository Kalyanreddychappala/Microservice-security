package in.co.practice.ms.read.util;

import in.co.practice.ms.read.dto.EmployeeDto;
import in.co.practice.ms.read.entity.Employee;

public class EmployeeUtils {

	public static Employee convertToEntity(EmployeeDto dto) {
		return new Employee(dto.getId(), dto.getName(), dto.getAge(), dto.getQualification());
	}

	public static EmployeeDto convertToDto(Employee entity) {
		return new EmployeeDto(entity.getId(), entity.getName(), entity.getAge(), entity.getQualification());
	}

}
