package com.yonsai.Day71_springboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

// 연락처 앱에 저장할 값들을 모아서 테이블로 만들기!
@Entity   // contact 테이블이야!
//@Data     // toString,set&getter 자동으로 만들어준다.
public class Contact {
	
	//JPA는 기본키(PK) 꼭 지정해야된다
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;   
	
	private String name;
	private String phone;
	private String email;
	private boolean active;  //활성 여부!
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	@Override
	public String toString() {
		return "Contact [id=" + id + ", name=" + name + ", phone=" + phone + ", email=" + email + ", active=" + active
				+ "]";
	}
	public Contact(Long id, String name, String phone, String email, boolean active) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.email = email;
		this.active = active;
	}
	public Contact() {
		super();
	}
	
	

}
