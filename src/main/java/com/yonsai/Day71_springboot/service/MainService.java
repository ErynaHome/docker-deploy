package com.yonsai.Day71_springboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.yonsai.Day71_springboot.entity.Contact;
import com.yonsai.Day71_springboot.repository.ContactRepository;

@Service  // 연락처 관리 앱에 관련된 실질적인 여러 처리를
		  // 하는 클래스
		  // 데이터베이스 전송 전 처리를 하는 클래스!
public class MainService {
	
	@Autowired
	private ContactRepository 디비접근;

	public List<Contact> nameSearch(String name) {
		System.out.println("서비스 안 nameSearch실행!");
		return 디비접근.findByName(name);
	}

	// 추후에 응용!
	//  번호를 누르는 순간마다 검색!
	public List<Contact> phoneSearch(String phone) {
		System.out.println("서비스 안 phoneSearch실행!");
		
		// 전화번호 어디에 있든 포함되면 검색 
		// Containing = LIKE %값%
		return 디비접근.findByPhoneContaining(phone);
	}

	public List<Contact> nameSortDesc() {
		System.out.println("서비스 - nameSortDesc()실행함");

		// JPA가 정렬 도구로 제공해준다. Sort
		// by(컬럼명)
		//  name필드를 기준으로 정렬해라!
		// sql -> order by name asc으로 자동 작성된다.
		
		return 디비접근.findAll(Sort.by("name")
								  .descending());
	}

	public List<Contact> nameSortAsc() {
		System.out.println("서비스 - nameSortAsc()실행함");
		
		return 디비접근.findAll(Sort.by("name"));
	}

	public Page<Contact> limit5() {
		System.out.println("서비스 - limit5()실행함");
		
		// PageRequest 페이징을 위한 page,size,sort정보
		// 를 가지고 있다 limit를 할 때 사용한다. 
		// 페이지처리할 때 순서 
		//  시작수는 데이터베이스 종류에 따라서 달라질 수있다!
		// ((페이지번호 -1) * 보여질 개수) + 시작 수    디비시작번호
		// Pageable 자동으로 계산하고 결과까지 준다. 
		//  - 몇 페이지의 데이터를 ,몇개씩 , 어떤순서로 가져올지
		//    알려만 주면 자동으로 결과를 준다.
		// Pageable(page번호,보여질개수,정렬방법)
		
		return 디비접근.findAll(PageRequest.of(0,5));
	}

	public Page<Contact> limit10() {
		System.out.println("서비스 - limit10()실행함");
		
		return 디비접근.findAll(PageRequest.of(0,  //현재페이지번호
											10,  // 보여질 개수
									Sort.by("name")
									    .descending()
				));
	}
}
