package com.yonsai.Day71_springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.yonsai.Day71_springboot.entity.Contact;
import com.yonsai.Day71_springboot.service.MainService;
import org.springframework.web.bind.annotation.RequestParam;


@Controller // 모든 URL을 처리하는 클래스!
public class MainController {

	@Autowired
	private MainService service;

	@GetMapping("/") // 조회!
	public String main() {
		System.out.println("메인페이지 보여줘!");

		return "main";
	}

	// 이름으로 검색했을 때 실행하는 메서드
	@PostMapping("/nameSearch")
	public String nameSearch(String name, Model 가방) {
		System.out.println("이름으로 검색하는 메서드실행!");
		System.out.println("전달받은 이름: " + name);

		List<Contact> user = service.nameSearch(name);

		System.out.println("서비스 실행 후");
		System.out.println("반환된 값: " + user);

		가방.addAttribute("user", user);

		return "main";
	}

	// 휴대폰 번호로 검색하는 실행하는 메서드
	@PostMapping("/phoneSearch")
	public String phoneSearch(String phone, Model 가방) {
		System.out.println("휴대폰 번호로 검색하는 실행하는 메서드");
		System.out.println("전달받은 번호: " + phone);

		// 휴대폰 번호를 전부 입력하는 사람은없다!
		// 앞이든 뒷쪽이든 4자리를 입력하면 검색할 수있도록!
		// 메서드를 만들것!
		List<Contact> user = service.phoneSearch(phone);

		가방.addAttribute("user", user);

		return "main";
	}

	// page.html 파일먼저 조회하는 메서드
	@GetMapping("/page")
	public String page() {
		System.out.println("정렬 페이지 보여줘!");
		return "page";
	}

	// 이름으로 오름차순 조회 버튼을 클릭했을 때 실행하는 메서드
	@GetMapping("/nameSortAsc")
	public String nameSortAsc(Model 가방) {

		System.out.println("컨트롤러 - nameSortAsc()실행함");

		// 1. 서비스한테 정렬 조회해줘!
		List<Contact> user = service.nameSortAsc();

		// 2. 조회된 값을 프론트(html)로 보내기!
		가방.addAttribute("user", user);

		return "page"; // page.html로 이동해라!
	}

	// 이름으로 내림차순 조회 버튼을 클릭했을 때 실행하는 메서드
	@GetMapping("/nameSortDesc")
	public String nameSortDesc(Model 가방) {
		System.out.println("컨트롤러 - nameSortDesc()실행함");

		// 1. 서비스한테 정렬 조회해줘!
		List<Contact> user = service.nameSortDesc();

		// 2. 조회된 값을 프론트(html)로 보내기!
		가방.addAttribute("user", user);

		return "page"; // page.html로 이동해라!
	}
	
	// 몇개만 가져가는 limit를 실행하는 메서드!
	@GetMapping("/limit5")
	public String limit5(Model 가방) {
		System.out.println("컨트롤러 - limit5()실행");
		
		// 1. 서비스 조회후 결과 받기
		//   Page인터페이스이기 때문에 List타입으로 변경하려면
		//   getContent()메서드를 이용해서 List타입으로
		//   변경해준다. 
		List<Contact> user =  service.limit5()
									 .getContent();
		
		// 2. 받은 결과 페이지로 보내기 
		가방.addAttribute("user", user);
		return "page";
	}
	
	// 이름을 기준으로 내림차순 정렬과 10개만 가져오는 메서드
	@GetMapping("/limit10")
	public String limit10AndOrderbyDesc(Model 가방) {
		System.out.println("컨트롤러 - limit10AndOrderbyDesc()실행");

		// 1. 서비스 조회후 결과 받기
		// .getContent()리스트로 꺼내주세요!
		List<Contact>  user = service.limit10()
									 .getContent();
		// 2. 페이지로 보내기!
		가방.addAttribute("user", user);
		
		return "page";
	}

	@GetMapping("/deploy")
	public String  testDeploy(){
		return "deploy";
	}



	

}
