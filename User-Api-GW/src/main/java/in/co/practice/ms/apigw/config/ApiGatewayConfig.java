package in.co.practice.ms.apigw.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Configuration
public class ApiGatewayConfig {
	@Value("${create.user.url}")
	private String createUserUrl;
	@Value("${read.single.user.url}")
	private String readSingleUserUrl;
	@Value("${delete.user.url}")
	private String deleteUserUrl;
	@Value("${update.user.url}")
	private String updateUserUrl;
	@Value("${read.all.records}")
	private String readAllRecords;
	
	
	
	  @Bean
	  public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
	  
	  return builder.routes().route("User Registration",r->r.path("/employees")
	  .and().method(HttpMethod.POST) 
	  .uri(createUserUrl))
	.route("user-read-all-records",r->r.path("/employees")
					  .and().method(HttpMethod.GET) 
					  .uri(readAllRecords)) 
	
	  .route("user-read-single-record",r->r.path("/employees/**")
	  .and().method(HttpMethod.GET) 
	  .uri(readSingleUserUrl))
	  
	  .route("user delete",r->r.path("/employees/**")
	  .and().method(HttpMethod.DELETE) 
	  .uri(deleteUserUrl))
	  
	  .route("user update",r->r.path("/employees/**") 
	  .and().method(HttpMethod.PUT)
	  .uri(updateUserUrl))
	  
	  
	  .build(); 
	  
	  
	  }
	 
	

	
	
}
