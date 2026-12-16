package com.san.cls;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

	@GetMapping("/first")
	public List<String> retList() {
		List<String> lia = new ArrayList<>();
		for (int i = 1; i < 101; i++) {
			lia.add("sqrt(" + i + ")=" + Math.sqrt(i));
		}
		return lia;
	}
	
	@PostMapping("/sec")
	public String retStr() {
		return "Post method of Service";
	}
	
	
}
