package com.example.test;

import com.example.math.*;

public class MathTest {
	
	public static void main(String[] args) {
		
		Calculator c1=new Calculator();
		
		double sum=c1.add(20, 14.5);
		System.out.println("Sum of "+sum);
		
		double difference=c1.sub(15,5);
		System.out.println("Subtraction result"+difference);
		
	}

}
