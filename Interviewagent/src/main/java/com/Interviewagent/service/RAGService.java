package com.Interviewagent.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Interviewagent.entity.Interviewvector;
import com.Interviewagent.repository.intrepo;

@Service
public class RAGService {
	private final EmbeddingService embeddingService;
	private final LLMService LLMService;
	private final intrepo repo;

	public RAGService(EmbeddingService e, LLMService l, intrepo r) {
		this.embeddingService = e;
		this.LLMService = l;
		this.repo = r;
	}

	public String answerQuestion(String question) {
		String questionEmbedding = embeddingService.getEmbeddingString(question);
		double similarityThreshold = 0.8; // Example threshold value, adjust as needed
		List<Interviewvector> relevantDocs = repo.findTopK(questionEmbedding, 5, similarityThreshold);

		if (relevantDocs.isEmpty()) {
			System.out.println("No relevant documents found for the question: " + question);
			return "No relevant data found in knowledge base.";
		}
		System.out.println("\nFound " + relevantDocs.size() + " relevant documents for the question: " + question);
		
		
		StringBuilder context = new StringBuilder();
		for (var doc : relevantDocs) {
			context.append(doc.getContent()).append("\n");
		}

		System.out.println("Constructing prompt");
		String prompt = "Answer the following question based on the provided context:" + "\n\nContext:\n"
				+ context.toString() + "\nQuestion:\n" + question;

		System.out.println("Prompt for LLM:\n" + prompt);
		return LLMService.getResponse(prompt);
}
}