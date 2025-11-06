package in.co.practice.ms.delete;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class UserDeleteApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserDeleteApplication.class, args);
	}

}
