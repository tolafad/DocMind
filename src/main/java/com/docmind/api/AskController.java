package com.docmind.api;

import com.docmind.api.dto.AskRequest;
import com.docmind.api.dto.AskResponse;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ask")
public class AskController {

	@PostMapping
	public AskResponse ask(@Valid @RequestBody AskRequest request) {
		return new AskResponse("DocMind is not wired to a model yet.", List.of());
	}

}
