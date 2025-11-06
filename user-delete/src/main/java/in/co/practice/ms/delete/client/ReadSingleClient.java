package in.co.practice.ms.delete.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import in.co.practice.ms.delete.dto.EmployeeDto;

@FeignClient(name="user-read-single-record",url="http://host.docker.internal:9091")
public interface ReadSingleClient {
	@GetMapping("/employees/{empid}")
	EmployeeDto readEmployee(@PathVariable int empid);
	
	

}
