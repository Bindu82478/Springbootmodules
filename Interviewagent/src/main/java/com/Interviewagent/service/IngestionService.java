package com.Interviewagent.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.Interviewagent.dto.Interviewdocument;
import com.Interviewagent.entity.Interviewvector;
import com.Interviewagent.repository.intrepo;

@Service
public class IngestionService {

	private final EmbeddingService e;
	private final intrepo repo;

	

	public IngestionService(EmbeddingService e, intrepo repo) {
		super();
		this.e = e;
		this.repo = repo;
	}

	public void ingest(Interviewdocument doc) {
		for (String chunk : chunkText(doc.getContent())) {
			float[] embedding = e.getEmbeddingFloat(chunk);
			String embeddingStr = Arrays.toString(embedding);

			System.out.println("Saving to DB...");
			repo.insertWithEmbedding(chunk, embeddingStr, doc.getExperienceLevel(), doc.getTopic());
		}
	}
	
	public List<String> chunkText(String text) {
		List<String> list = new ArrayList<>();
		
		for (int i = 0; i < text.length(); i += 500) { // 800 characters
			String chunk = text.substring(i, Math.min(text.length(), i + 500));
			// substring(start, end(min(800, 500))
			// substring(0, 500) | 2nd Iteration = substring(500, 800)
			list.add(chunk);
		}
		return list;
	}
	
	public List<Interviewvector> retrieveAllDocs() {
		return repo.findAll();
	}
}
