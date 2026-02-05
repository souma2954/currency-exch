package com.currency.exchange.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.currency.exchange.entity.CurrencyExchange;

@Repository
public interface CurrencyExchangeRepository extends JpaRepository<CurrencyExchange, Integer> {
	
	@Query("Select rate from CurrencyExchange where from =:from and to =:to")
	public Double findRateByFromAndTo(@Param("from") String from,@Param("to") String to);

}
