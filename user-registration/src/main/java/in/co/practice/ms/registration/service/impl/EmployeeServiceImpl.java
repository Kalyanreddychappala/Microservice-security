package in.co.practice.ms.registration.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.co.practice.ms.registration.dto.EmployeeDto;
import in.co.practice.ms.registration.exceptions.DuplicateEmployeePresent;
import in.co.practice.ms.registration.repo.EmployeeRepo;
import in.co.practice.ms.registration.service.EmployeeService;
import in.co.practice.ms.registration.util.EmployeeUtils;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepo repo;

	@Override
	public EmployeeDto saveEmployee(EmployeeDto dto) throws DuplicateEmployeePresent {
		
		if(repo.findById(dto.getId()).isPresent()) {
			throw new DuplicateEmployeePresent("Employee Already Existed: "+dto.getId());
		}
		return EmployeeUtils.getEmployeeDtoFromEntity(repo.save(EmployeeUtils.getEmployeeFromDto(dto)));
	}

}
