package com.office.ex.inheri;

public class MainClass {

	public static void main(String[] args) {
		
		ChildClass childClass = 
				new ChildClass();
		
		int myMoney = childClass.money;
		System.out.println("myMoney: " + myMoney); // 1000
		
		/*
		String myName = childClass.name; 
		System.out.println("myName: " + myName);  // 홍길동
		*/
		
		childClass.doDrive();
		// childClass.doDrink();
		
		childClass.doGoStop();
		
		// java언어는 c++과 달리 단일 상속만 가능하고, 다중 상속은 불가하다.
		
		
	}
	
}
