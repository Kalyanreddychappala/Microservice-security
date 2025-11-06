package in.co.practice.ms.delete.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class EmployeeConfig {
	@Bean
	public RestTemplate createRestTemplate() {
	return new RestTemplate();	
	}
	

}
