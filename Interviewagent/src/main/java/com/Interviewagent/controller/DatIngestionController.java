package com.Interviewagent.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Interviewagent.dto.Interviewdocument;
import com.Interviewagent.entity.Interviewvector;
import com.Interviewagent.service.IngestionService;

@RestController
public class DatIngestionController {
	private final IngestionService service;
	

	public DatIngestionController(IngestionService service) {
		super();
		this.service = service;
	}

	@PostMapping("/ingest")
	public String ingest(@RequestBody Interviewdocument doc) {
		service.ingest(doc);
		return "Data ingestion Successful.";
	}

	@GetMapping("/vectors")
	public List<Interviewvector> retrieveAllDocs() {
		return service.retrieveAllDocs();
	}
}
