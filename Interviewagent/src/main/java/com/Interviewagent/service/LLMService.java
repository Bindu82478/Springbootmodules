package com.Interviewagent.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;



@Service
public class LLMService {

	
	private ChatModel chatModel;
		public LLMService(ChatModel chatModel) {
			this.chatModel = chatModel;
		}

		public String getResponse(String prompt) {

			OpenAiChatOptions options = OpenAiChatOptions.builder()
					.model("gpt-5.1")
					.maxCompletionTokens(1000)
					.temperature(0.2)
					.build();
			
			ChatResponse response = chatModel.call(new Prompt(prompt, options));

			return response.getResult().getOutput().getText();
		}
}
