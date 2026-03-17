package com.yonsai.Day71_springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Day71SpringbootApplication {

	public static void main(String[] args) {
		SpringApplication.run(Day71SpringbootApplication.class, args);
	}

}

/*
 * JPA (Java Persistence API)
 *  - 데이터베이스를 다루는 표준 규칙
 *  - 이 규칙대로 쓰면 DB랑 이렇게 연결해라!  
 *  - 자바 객체를 DB에 자동으로 넣고 꺼내주는 약속!
 *  
 * Entity 
 *  - DB테이블을 자바 객체로 표현 
 *  - 테이블1개 = 클래스1개
 *  - DB설계도 
 *  
 * Repository
 *  - DB접근 전용 창구!
 *  - SQL 대신 메서드 이름으로 요청한다. 
 * 
 * 영속성 
 *  - JPA가 객체 상태를 확인하고 바뀌면 자동으로 DB에 저장하는
 *   역할
 *  - DB와 연결된 객체 보관소
 *  
 *  연락처 관리앱 전체 실행 순서
 *  화면(입력/버튼)
   	   ↓
	Controller
	   ↓
	 Service
	   ↓
	Repository (JPA)
	   ↓
	Database

 *  
 */











