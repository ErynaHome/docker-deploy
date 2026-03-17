package com.yonsai.Day71_springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yonsai.Day71_springboot.entity.Contact;

public interface ContactRepository 
					extends JpaRepository<Contact, Long>{
	
	// 기본적으로 JPA는 CRUD가 기본키에 맞춰져있다.
	// 그래서 다른 컬럼들로 검색을 하고 싶을 경우에는 
	// 내가 직접 ContactRepository에 작성해야된다.
	// 검색을 할 때 JPA에 정해놓은 규칙!
	// 공식 규칙! (findBy + 컬럼명(엔티티필드명))
	//  * 엔티티에 있는 필드 이름과 정확히 일치해야된다*
	//  * 대소문자 규칙* 
	
	//이름으로 검색 하는 메서드 생성 
	List<Contact> findByName(String name);

	// 번호 4자리를 받아서 포함되어있는 모든 정보를 검색한다.
	List<Contact> findByPhoneContaining(String phone);
	
	
	
	
}
