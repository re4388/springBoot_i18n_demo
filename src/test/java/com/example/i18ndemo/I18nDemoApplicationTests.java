package com.example.i18ndemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Locale;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@SpringBootTest
@AutoConfigureMockMvc
class I18nDemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void helloDefault() throws Exception {
		mockMvc.perform(get("/hello"))
				.andExpect(jsonPath("$.error").value("this is hello"));
	}

	@Test
	void helloZhTW() throws Exception {
		mockMvc.perform(get("/hello")
						.header("Accept-Language", "en"))
				.andExpect(jsonPath("$.error").value("this is hello"));
	}

	@Test
	void helloEn() throws Exception {
		mockMvc.perform(get("/hello")
						.header("Accept-Language", "zh-TW"))
				.andExpect(jsonPath("$.error").value("這是嗨"));
	}
}
