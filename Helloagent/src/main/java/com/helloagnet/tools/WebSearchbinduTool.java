package com.helloagnet.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class WebSearchbinduTool {

	

	@Value("${searchpapi.api-key}")
	private String apiKey;

	RestTemplate restTemplate = new RestTemplate();
	public WebSearchbinduTool() {
        this.restTemplate = new RestTemplate(); 
	}

	@Tool(name = "web_search", description = "Search latest data from internet")
	public String search(String query) {
		 String url = UriComponentsBuilder
	                .fromUriString("https://www.searchapi.io/api/v1/search")
	                .queryParam("q", query)
	                .queryParam("api_key", apiKey)
	                .queryParam("engine", "google")
	                .toUriString();

		 String response = restTemplate.getForObject(url, String.class);

		 return response;
	}

}