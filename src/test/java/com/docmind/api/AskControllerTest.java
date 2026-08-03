package com.docmind.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(AskController.class)
class AskControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void askReturnsCannedAnswerWithNoSources() throws Exception {
		mockMvc.perform(post("/api/ask")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"question\":\"What is DocMind?\"}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.answer").value("DocMind is not wired to a model yet."))
				.andExpect(jsonPath("$.sources").isArray())
				.andExpect(jsonPath("$.sources").isEmpty());
	}

	@Test
	void askRejectsBlankQuestion() throws Exception {
		mockMvc.perform(post("/api/ask")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"question\":\"\"}"))
				.andExpect(status().isBadRequest());
	}

}
