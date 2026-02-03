package com.reply.streaming.controller;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import com.reply.streaming.repository.PaymentRepository;
import com.reply.streaming.repository.UserRepository;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static com.reply.streaming.util.ControllerTestDataHelper.*;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PaymentRepository paymentRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@AfterEach
	void cleanup() {
		paymentRepository.deleteAll();
		userRepository.deleteAll();
	}

	@Test
	void registerUserSuccess() throws Exception {
		String payload = validUserPayload();

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(payload))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.username").value("user123"))
				.andExpect(jsonPath("$.creditCardNumber").value("****5678"));
	}

	@Test
	void registerUserUnderage() throws Exception {
		String payload = underageUserPayload(LocalDate.now().minusYears(10));

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(payload))
				.andExpect(status().isForbidden())
				.andExpect(jsonPath("$.message").value("User must be at least 18 years old"));
	}

	@Test
	void registerUserValidationFailure() throws Exception {
		String payload = invalidUserPayload();

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(payload))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("Email must be valid"));
	}

	@Test
	void registerDuplicateUsernameCaseInsensitive() throws Exception {
		String firstPayload = userPayloadWithoutCreditCard("User", "first@example.com");
		String secondPayload = userPayloadWithoutCreditCard("user", "second@example.com");

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(firstPayload))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(secondPayload))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value("Username already exists"));
	}

	@Test
	void registerDuplicateEmail() throws Exception {
		String firstPayload = userPayloadWithoutCreditCard("UserA", "dup@example.com");
		String secondPayload = userPayloadWithoutCreditCard("UserB", "dup@example.com");

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(firstPayload))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(secondPayload))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value("Email already registered"));
	}

	@Test
	void registerDuplicateCreditCard() throws Exception {
		String firstPayload = userPayloadWithCreditCard("UserA", "first@example.com", VALID_CREDIT_CARD);
		String secondPayload = userPayloadWithCreditCard("UserB", "second@example.com", VALID_CREDIT_CARD);

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(firstPayload))
				.andExpect(status().isCreated());

		mockMvc.perform(post("/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(secondPayload))
				.andExpect(status().isConflict())
				.andExpect(jsonPath("$.message").value("Credit card already registered"));
	}

	@Test
	void listUsersWithCreditCardFilter() throws Exception {
		createUserWithCreditCard(userRepository, passwordEncoder, "cardUser", "card@example.com", VALID_CREDIT_CARD);
		createUserWithCreditCard(userRepository, passwordEncoder, "noCardUser", "nocard@example.com", null);

		mockMvc.perform(get("/users?creditCard=Yes"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(1));

		mockMvc.perform(get("/users?creditCard=No"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(1));
	}

}

