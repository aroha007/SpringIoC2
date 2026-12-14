package com.green.basic.loose;

import org.springframework.stereotype.Component;

@Component("espressoCoffeeMachine")
public class EspressoCoffeeMachine implements CoffeeMachine {

	@Override
	public String brew() {
		return "에스프레소커피머신으로 커피추출하기";
	}

}
