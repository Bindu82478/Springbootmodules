package com.Interviewagent.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Interviewagent.service.RAGService;

//import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
public class RAGController {

	private final RAGService ragService;
	public RAGController(RAGService ragService) {
		this.ragService = ragService;
	}

	@PostMapping("/ask")
	public String ask(@RequestBody String question) {
		return ragService.answerQuestion(question);
	}
}