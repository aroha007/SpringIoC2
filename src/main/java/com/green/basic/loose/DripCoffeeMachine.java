package com.green.basic.loose;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("dripCoffeeMachine")
public class DripCoffeeMachine implements CoffeeMachine {

	@Override
	public String brew() {		
		return "드립커피머신으로 커피 추출하기";
	}

}
