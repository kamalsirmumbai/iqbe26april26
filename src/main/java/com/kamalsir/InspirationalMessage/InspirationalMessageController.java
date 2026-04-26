package com.kamalsir.InspirationalMessage;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins="*")
public class InspirationalMessageController {

	private final InspirationalMessageService service;

	public InspirationalMessageController(InspirationalMessageService service) {
		this.service = service;
	}

	@GetMapping("/giq")
	public Map<String, String> giq() {
		return service.giq();
	}
}
