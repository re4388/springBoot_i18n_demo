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
	void testWelcomeDefault() throws Exception {
		mockMvc.perform(get("/welcome"))
				.andExpect(status().isOk())
				.andExpect(content().string("Welcome to our application!"));
	}

	@Test
	void testWelcomeZhTW() throws Exception {
		mockMvc.perform(get("/welcome").header("Accept-Language", "zh-TW"))
				.andExpect(status().isOk())
				.andExpect(content().string("歡迎來到我們的應用程式！"));
	}

	@Test
	void testErrorDefault() throws Exception {
		mockMvc.perform(get("/test-error").param("id", "999"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("User with ID 999 not found."));
	}

	@Test
	void testErrorZhTW() throws Exception {
		mockMvc.perform(get("/test-error")
						.param("id", "999")
						.header("Accept-Language", "zh-TW"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("找不到 ID 為 999 的使用者。"));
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
