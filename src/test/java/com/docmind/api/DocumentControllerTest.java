package com.docmind.api;

import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(DocumentController.class)
class DocumentControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void uploadReturnsAcceptedWithGeneratedIdAndReceivedStatus() throws Exception {
		MockMultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "hello".getBytes());

		mockMvc.perform(multipart("/api/documents").file(file))
				.andExpect(status().isAccepted())
				.andExpect(jsonPath("$.id", notNullValue()))
				.andExpect(jsonPath("$.status").value("RECEIVED"));
	}

}
