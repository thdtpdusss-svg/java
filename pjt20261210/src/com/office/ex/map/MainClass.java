package com.office.ex.map;

import java.util.HashMap;
import java.util.Iterator;

public class MainClass {
	
	public static void main(String[] args) {
		
		/*
		 * HashMap
		 */
		
		HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
		
//		데이터추가
		hashMap.put("박찬호", 80);
		hashMap.put("박지성", 90);
		hashMap.put("박세리", 90);
		
//		데이터조회
		int score = hashMap.get("박찬호");
		System.out.println("score :" + score);
		
//		전체데이터조회
		Iterator<String> iter = hashMap.keySet().iterator();  // => 박찬호, 박지성, 박세리 (데이터를 자리를 옮겨가면서 조회해줌)
		while (iter.hasNext()) {
			String key = iter.next();
			int value = hashMap.get(key);
			
			System.out.println("key:" + key + "value:" + value);
		}
		
//		데이터수정
		System.out.println(hashMap.get("박찬호"));
		hashMap.put("박찬호", 100);
		
//		데이터삭제
		hashMap.remove("박찬호");
	}

}
