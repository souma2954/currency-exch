package com.currency.exchange.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.currency.exchange.service.CurrencyExchangeService;

@RestController
@RequestMapping("/exchange-rate/{from}/to/{to}")
public class CurrencyExchangeController {
	
	@Value("${server.port}")
	private String port;
	@Autowired
	private CurrencyExchangeService exchangeService;
	
	private Logger myLogger = LoggerFactory.getLogger(CurrencyExchangeController.class);
	
	@GetMapping
	public Double getCurrencyExchangeRate(@PathVariable String from,@PathVariable String to) {
		
		myLogger.info("getCurrencyExchangeRate is being called");
		System.out.print(from+" *******************  "+to);
		System.out.println("Port number ----------->  "+port);
		return exchangeService.getCurrencyExchangeRate(from, to);
		
	}

}
