package com.piyuandjava;

import org.springframework.stereotype.Component;

@Component
public class Car {

	Car(){
		System.out.println("car constructour called");
	}
	
	void show() {
		System.out.println("show me work");
	}
}
