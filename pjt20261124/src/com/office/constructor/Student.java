package com.office.constructor;

public class Student {

// 속성 // 초기화 되는 값
String name; // null
int grade; // 0
int age; // 0
String major; // null
// 생성자 : 생성된 객체를 온전히 자리잡게 함
// 생성자 오버로딩(overloading, 과적) : 생성자를 여러개 명시
// 생성자 오버로딩의 조건은 매개변수의 갯수나 타입이 달라야함
// 생성자를 명시 하지 않아도 컴파일러가 알아서 넣어줌
// 이걸 default 생성자라고 함
// 컴파일러가 디폴트 생성자를 만드는 조건은 생성자가 아무것도 없어야함
public Student(String name) {
System.out.println("constructor");
this.name = name;
}
public Student(String name, int grade, int age, String major) {
System.out.println("constructor");
this.name = name;
this.grade = grade;
this.age = age;
this.major = major;
}
// 기능
public int printInfo() {
System.out.println("Name: " + name);
System.out.println("Grade: " + grade);
System.out.println("Age: " + age);
System.out.println("Major: " + major);

// 데이터를 반환할때는 return을 써주고 값을 써줄때 void 자리에 데이터타입을 써주면 된다.
return 10;
}

// 접근 제한자(제어자)
// default: 같은 패키지 안에 있는 클래스인 경우에만 공개 접근자를 명시하지 않으면 디폴트적용
// protected : 상속관계에 있을때만 공개
// public : 공개
// private : 비공개

// 메서드 이름:동사+목적어로 작명하는 것이 관례
// (): 파라미터(매개변수) 받는 곳
// {...}:메서드 실행 구문
// void:반환되는 데이터의 타입이 없을때
//
}