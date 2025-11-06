package in.co.practice.ms.read.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.co.practice.ms.read.dto.EmployeeDto;
import in.co.practice.ms.read.exception.NoEmployeeExisted;
import in.co.practice.ms.read.repo.EmployeeRepo;
import in.co.practice.ms.read.service.EmployeeService;
import in.co.practice.ms.read.util.EmployeeUtils;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepo repo;
	@Override
	public EmployeeDto get(int empid) throws NoEmployeeExisted {
		if(repo.findById(empid).isEmpty()) {
			throw new NoEmployeeExisted("No Employee Details are Existed on the given Id: "+empid);
		}
		
		return EmployeeUtils.convertToDto(repo.findById(empid).get());
	}

}
