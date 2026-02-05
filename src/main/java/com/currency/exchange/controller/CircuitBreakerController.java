package com.currency.exchange.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;

@RestController
@RequestMapping("/sample-api")
public class CircuitBreakerController {
	
	private Logger logger = LoggerFactory.getLogger(CircuitBreakerController.class);
	
	@GetMapping
	//@Retry(name="default")
	//@Retry(name="sample-api", fallbackMethod="hardCodedResponse")
	//@CircuitBreaker(name="default", fallbackMethod="hardCodedResponse")
	//@RateLimiter(name="default")
	@Bulkhead(name="default")
	public String getSampleApi() {
		logger.info("Sample API called");
		/*ResponseEntity<String> entity = new RestTemplate().getForEntity("http://localhost:8080/some-dummy-url",
				String.class);
		return entity.getBody();
		*/
		return "Sample-API";
	} 
	
	public String hardCodedResponse(Exception ex) {
		return "HardCoded Response";
	}
}
