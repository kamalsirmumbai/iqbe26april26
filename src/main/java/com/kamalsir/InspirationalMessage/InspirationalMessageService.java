package com.kamalsir.InspirationalMessage;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class InspirationalMessageService {

	private final RestTemplate restTemplate;

	// Constructor Injection
	public InspirationalMessageService(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	public Map<String, String> giq() {

		Map<String, String> data = new HashMap<>();

		try {
			String url = "https://zenquotes.io/api/random";

			// API returns array → Map[]
			Map[] response = restTemplate.getForObject(url, Map[].class);

			// take first element
			Map quoteObj = response[0];

			data.put("status", "success");
			data.put("quote", quoteObj.get("q").toString());
			data.put("author", quoteObj.get("a").toString());

		} catch (Exception e) {
			data.put("status", "failed");
			data.put("errmsg", e.getMessage());
		}
		return data;
	}
}
