package com.green.basic.loose;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class CoffeeMaker {
	@Autowired
	@Qualifier("espressoCoffeeMachine")
	private  CoffeeMachine  coffeeMachine;  // interface
		
	// Method
	@PostConstruct
	public void makeCoffee() {
		System.out.println( coffeeMachine.brew()  );
	} 
	  
	
}
