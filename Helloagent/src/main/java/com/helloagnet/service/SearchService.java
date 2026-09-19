package com.helloagnet.service;

import java.time.LocalDate;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.helloagnet.tools.WebSearchbinduTool;

@Service
public class SearchService {

	private final ChatClient chatClient;
	private final WebSearchbinduTool webSearchTool;

	@Autowired
	public SearchService(ChatClient.Builder chatClient, WebSearchbinduTool webSearchTool) {
		super();
		this.chatClient = chatClient.build();
		this.webSearchTool = webSearchTool;
	}





	public String search(String userQuery) {
		ToolCallback[] callbacks = ToolCallbacks.from(webSearchTool);

		return chatClient.prompt()
				.system("""
					You are an AI assistant. Rules:
					- If question needs latest or real-time data → use web_search tool
					- Always include current year when searching
					- Extract useful info from tool response and summarize""")
				.user("Today's date is " + LocalDate.now() + ". " + userQuery)
				.tools((Object) callbacks)
				.call()  //call to AI Model
				.content();
	}
}