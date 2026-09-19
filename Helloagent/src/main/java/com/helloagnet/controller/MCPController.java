package com.helloagnet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.helloagnet.service.SearchService;

@RestController
public class MCPController {

	private final SearchService searchService;

	

	public MCPController(SearchService searchService) {
		super();
		this.searchService = searchService;
	}



	@GetMapping("/search")
	public String search(@RequestParam String query) {
		return searchService.search(query);
	}
}