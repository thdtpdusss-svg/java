package com.office.constructor;

public class Car01 {
	
//	속성
	private int size;
	private int displacement;
	private int price;
	private int weight;
	private String name;
	
//	ctrl+스페이스바 누르면 자동생성
	public Car01() {
		// TODO Auto-generated constructor stub
}
	
	public Car01(int size, int displacement, int price, int weight, String name) {
		this.size = size;
		this.displacement = displacement;
		this.price = price;
		this.weight = weight;
		this.name = name;
	}

	public Car01(int size, int displacement) {
		this.size = size;
		this.displacement = displacement;
	}

//	Getters&Setters : 우클릭 source->에서 선택
	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public int getDisplacement() {
		return displacement;
	}

	public void setDisplacement(int displacement) {
		this.displacement = displacement;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public int getWeight() {
		return weight;
	}

	public void setWeight(int weight) {
		this.weight = weight;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	

	
	

}
