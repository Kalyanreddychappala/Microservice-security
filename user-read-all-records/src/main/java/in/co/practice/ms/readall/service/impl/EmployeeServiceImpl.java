package in.co.practice.ms.readall.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.co.practice.ms.readall.dto.EmployeeDto;
import in.co.practice.ms.readall.entity.Employee;
import in.co.practice.ms.readall.exception.NoEmployeeDataExisted;
import in.co.practice.ms.readall.repo.EmployeeRepo;
import in.co.practice.ms.readall.service.EmployeeService;
import in.co.practice.ms.readall.util.EmployeeUtil;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepo repo;

	@Override
	public List<EmployeeDto> getAll() throws NoEmployeeDataExisted {
		if(repo.findAll().isEmpty()) {
			throw new NoEmployeeDataExisted("No Employees Details are Existed");
		}
	
		List<Employee> result=repo.findAll();
		return result.stream()
				.map(EmployeeUtil::convertToDto)
				.collect(Collectors.toList());
	}

}
