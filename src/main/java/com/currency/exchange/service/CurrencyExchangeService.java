package com.currency.exchange.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.currency.exchange.repository.CurrencyExchangeRepository;

@Service
public class CurrencyExchangeService {
	
	@Autowired
	private CurrencyExchangeRepository exchangeRepository;
	
	public Double getCurrencyExchangeRate(String from,String to) {
		
		return exchangeRepository.findRateByFromAndTo(from,to);
		
	}

}
