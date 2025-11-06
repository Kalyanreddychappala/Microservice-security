package in.co.practice.ms.update.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.co.practice.ms.update.dto.EmployeeDto;
import in.co.practice.ms.update.exception.NoDataExisted;
import in.co.practice.ms.update.repo.EmployeeRepo;
import in.co.practice.ms.update.service.EmployeeService;
import in.co.practice.ms.update.util.EmployeeUtil;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeRepo repo;
	@Override
	public EmployeeDto update(int id,EmployeeDto dto) throws NoDataExisted {
		if(repo.findById(id).isEmpty()) {
			throw new NoDataExisted("No Employee Existed By Given Id: "+id);
		}
		return EmployeeUtil.convertToDto(repo.save(EmployeeUtil.ConvertToEntity(dto)));
	}

}
