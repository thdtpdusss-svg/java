package com.office.ex;

public class DataTypt {
	
	public static void main(String[] args) {
		
		/*
		 * 데이터 타입(Data type)이란,
		 * 메모리에 데이터가 저장될 때 데이터에 따라서 할당 받는 메모리 크기가
		 * 다르게 되는데, 예를 들어 정수는 1~8byte, 실수는 4~8byte의 크기가 할당된다.
		 * 이것을 데이터 타입이라고 한다.
		 */
		
	//1. 정수 데이터 타입
	//1-1. byte 1byte  -128~127 사용 가능
		
		byte byteVar = 127;
		System.out.println("byteVar : " + byteVar);
	

	//1-2. short 2byte  -32768~32767
		short shortVar = 32767;

		System.out.println("shortVar : " + shortVar);
		
	//1-3. int 4byte  -2147483648~2147483647
		
		int intVar = 2147483647;
		System.out.println("intVar : " + intVar);
		
	//1-4 long 8byte -9223372036854775808~9223372036854775807
		
		long longVar = 9223372036854775807L;
		System.out.println("longVar : " + longVar);
		
		/* 2. 실수형 데이터 타입
		 * */
		// 2-1 float  4byte
		float floatVar = 3.14f;
		System.out.println("float:" + floatVar);
		
		 //* 2-2 djouble 8byte
		double doubleVar = 3.141592;
		System.out.println("doubleVar:" + doubleVar);
		
		// 3. 논리형(boolean) 1byte  참(true) or 거짓(false)
		boolean booleanVar = true;
		System.out.println("booleanVar:" + booleanVar);
		
		boolean isMember = true;
		
		//4. 문자 데이터 타입 char 2byte
		char charVar = 'A';
		System.out.println("charVar:" + charVar);
		
		// 참고 
		// 빈(empty) 문자 '', 공백(space) 문자  '  '
		
		// 5. 문자열 String 
		String str1 = "Hello";
		System.out.println("str1:" + str1);
		
		}
}


