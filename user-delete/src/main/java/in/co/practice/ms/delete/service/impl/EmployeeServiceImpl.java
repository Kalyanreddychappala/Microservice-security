package in.co.practice.ms.delete.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import in.co.practice.ms.delete.client.ReadSingleClient;
import in.co.practice.ms.delete.dto.EmployeeDto;
import in.co.practice.ms.delete.exception.NoDataExisted;
import in.co.practice.ms.delete.repo.EmployeeRepo;
import in.co.practice.ms.delete.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepo repo;
	@Autowired
	private RestTemplate restTemplate;
	@Autowired
	private ReadSingleClient readSingleClient;
	@Override
	public void delete(int id) throws NoDataExisted {
		/*
		 * if(repo.findById(id).isEmpty()) { throw new
		 * NoDataExisted("No Employee Existed in the given Id: "+id); }
		 */
		try {
			/*
			 * EmployeeDto
			 * dto=restTemplate.getForObject("http://host.docker.internal:9091/employees/"+
			 * id, EmployeeDto.class);
			 */
			EmployeeDto dto=readSingleClient.readEmployee(id);
		System.out.println("Response: "+dto);
		if(dto!=null) {
			repo.deleteById(id);
		}
		}catch(Exception e) {
			e.printStackTrace();
			throw new NoDataExisted("No Employee Existed given id: "+id);
		}

	}

}

