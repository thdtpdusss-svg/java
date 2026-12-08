package com.office.ex;

public class ArrayClassEx {
	public static void main(String[] args) {
		
		int marks[] = new int[4];
		marks[0] = 65;
		marks[1] = 70;
		marks[2] = 75;
		marks[3] = 80;
		for(int i = 0; i < marks.length; i++) {
			System.out.println(i + marks[i]);
		}
		
	}

}
