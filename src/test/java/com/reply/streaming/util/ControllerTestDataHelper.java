package com.reply.streaming.util;

import com.reply.streaming.model.User;
import com.reply.streaming.repository.UserRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.security.crypto.password.PasswordEncoder;

public final class ControllerTestDataHelper {
	private ControllerTestDataHelper() {
	}

	public static final String VALID_CREDIT_CARD = "1234567812345678";
	public static final String INVALID_CREDIT_CARD = "9999999999999999";
	public static final BigDecimal VALID_AMOUNT = new BigDecimal("9.99");
	public static final String VALID_PASSWORD = "Password1!";

	public static String validUserPayload() {
		return """
				{
				  "username": "User123",
				  "password": "%s",
				  "email": "user@example.com",
				  "dateOfBirth": "2000-01-01",
				  "creditCardNumber": "%s"
				}
				""".formatted(VALID_PASSWORD, VALID_CREDIT_CARD);
	}

	public static String underageUserPayload(LocalDate dateOfBirth) {
		return """
				{
				  "username": "YoungUser",
				  "password": "%s",
				  "email": "young@example.com",
				  "dateOfBirth": "%s"
				}
				""".formatted(VALID_PASSWORD, dateOfBirth);
	}

	public static String invalidUserPayload() {
		return """
				{
				  "username": "User123",
				  "password": "%s",
				  "email": "not-an-email",
				  "dateOfBirth": "2000-01-01"
				}
				""".formatted(VALID_PASSWORD);
	}

	public static String userPayloadWithoutCreditCard(String username, String email) {
		return """
				{
				  "username": "%s",
				  "password": "%s",
				  "email": "%s",
				  "dateOfBirth": "2000-01-01"
				}
				""".formatted(username, VALID_PASSWORD, email);
	}

	public static String userPayloadWithCreditCard(String username, String email, String cardNumber) {
		return """
				{
				  "username": "%s",
				  "password": "%s",
				  "email": "%s",
				  "dateOfBirth": "2000-01-01",
				  "creditCardNumber": "%s"
				}
				""".formatted(username, VALID_PASSWORD, email, cardNumber);
	}

	public static String paymentPayloadWithCardAndAmount(String cardNumber, BigDecimal amount) {
		return """
				{
				  "creditCardNumber": "%s",
				  "amount": %s
				}
				""".formatted(cardNumber, amount);
	}

	public static String invalidPaymentPayload() {
		return """
				{
				  "creditCardNumber": "123",
				  "amount": %s
				}
				""".formatted(VALID_AMOUNT);
	}

	public static void createUserWithCreditCard(UserRepository userRepository,
			PasswordEncoder passwordEncoder,
			String username,
			String email,
			String creditCardNumber) {
		User user = new User();
		user.setUsername(username.toLowerCase());
		user.setPasswordHash(passwordEncoder.encode(VALID_PASSWORD));
		user.setEmail(email);
		user.setDateOfBirth(LocalDate.of(1990, 1, 1));
		user.setCreditCardNumber(creditCardNumber);
		userRepository.save(user);
	}
}

