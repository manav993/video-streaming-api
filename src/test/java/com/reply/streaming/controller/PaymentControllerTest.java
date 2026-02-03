package com.reply.streaming.controller;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import com.reply.streaming.repository.PaymentRepository;
import com.reply.streaming.repository.UserRepository;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static com.reply.streaming.util.ControllerTestDataHelper.*;

@SpringBootTest
@AutoConfigureMockMvc
class PaymentControllerTest {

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
	void createPaymentSuccess() throws Exception {
		createUserWithCreditCard(userRepository, passwordEncoder, "payuser", "pay@example.com", VALID_CREDIT_CARD);
		String payload = paymentPayloadWithCardAndAmount(VALID_CREDIT_CARD, VALID_AMOUNT);

		mockMvc.perform(post("/payments")
						.contentType(MediaType.APPLICATION_JSON)
						.content(payload))
				.andExpect(status().isCreated());
	}

	@Test
	void createPaymentUnknownCard() throws Exception {
		String payload = paymentPayloadWithCardAndAmount(INVALID_CREDIT_CARD, VALID_AMOUNT);

		mockMvc.perform(post("/payments")
						.contentType(MediaType.APPLICATION_JSON)
						.content(payload))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message").value("Credit card not registered"));
	}

	@Test
	void createPaymentValidationFailure() throws Exception {
		String payload = invalidPaymentPayload();

		mockMvc.perform(post("/payments")
						.contentType(MediaType.APPLICATION_JSON)
						.content(payload))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("Credit card must be exactly 16 digits"));
	}

	@Test
	void createPaymentNegativeAmount() throws Exception {
		String payload = paymentPayloadWithCardAndAmount(VALID_CREDIT_CARD, new BigDecimal("-1"));

		mockMvc.perform(post("/payments")
						.contentType(MediaType.APPLICATION_JSON)
						.content(payload))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("Amount must be positive"));
	}

}

