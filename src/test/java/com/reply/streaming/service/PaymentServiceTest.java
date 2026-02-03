package com.reply.streaming.service;

import com.reply.streaming.dto.PaymentRequest;
import com.reply.streaming.dto.PaymentResponse;
import com.reply.streaming.exception.CreditCardNotFoundException;
import com.reply.streaming.mapper.PaymentMapper;
import com.reply.streaming.model.Payment;
import com.reply.streaming.model.User;
import com.reply.streaming.repository.PaymentRepository;
import com.reply.streaming.repository.UserRepository;
import com.reply.streaming.util.InputSanitizer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {
	private static final Long VALID_USER_ID = 1L;
	private static final String VALID_USERNAME = "testuser";
	private static final String VALID_EMAIL = "test@example.com";
	private static final LocalDate VALID_DATE_OF_BIRTH = LocalDate.of(1990, 1, 1);
	private static final String VALID_CREDIT_CARD = "1234567812345678";
	private static final String MASKED_CREDIT_CARD = "****5678";
	private static final Long VALID_PAYMENT_ID = 100L;
	private static final BigDecimal VALID_AMOUNT = new BigDecimal("9.99");
	private static final String INVALID_CREDIT_CARD = "9999999999999999";

	@Mock
	private UserRepository userRepository;

	@Mock
	private PaymentRepository paymentRepository;

	@InjectMocks
	private PaymentService paymentService;

	@Spy
	private PaymentMapper paymentMapper = new PaymentMapper();

	@Spy
	private InputSanitizer inputSanitizer = new InputSanitizer();

	private User testUser;
	private Payment savedPayment;
	private PaymentRequest validRequest;

	@BeforeEach
	void setUp() {
		testUser = buildValidUser();
		savedPayment = buildValidPayment(testUser);
		validRequest = buildValidPaymentRequest();
	}

	@Test
	void shouldCreatePaymentSuccessfullyWithValidCreditCard() {
		// Arrange
		when(userRepository.findByCreditCardNumber(VALID_CREDIT_CARD))
				.thenReturn(Optional.of(testUser));
		when(paymentRepository.save(any(Payment.class))).thenReturn(savedPayment);

		// Act
		PaymentResponse response = paymentService.createPayment(validRequest);

		// Assert
		assertNotNull(response);
		assertEquals(VALID_PAYMENT_ID, response.id());
		assertEquals(VALID_USER_ID, response.userId());
		assertEquals(VALID_USERNAME, response.username());
		assertEquals(MASKED_CREDIT_CARD, response.creditCardNumber()); // Masked!
		assertEquals(VALID_AMOUNT, response.amount());
		assertNotNull(response.createdAt());

		verify(userRepository).findByCreditCardNumber(VALID_CREDIT_CARD);
		verify(paymentRepository).save(any(Payment.class));
	}

	@Test
	void shouldThrowCreditCardNotFoundExceptionWhenCardDoesNotExist() {
		// Arrange
		when(userRepository.findByCreditCardNumber(INVALID_CREDIT_CARD))
				.thenReturn(Optional.empty());

		PaymentRequest invalidRequest = buildInvalidPaymentRequest();

		// Act & Assert
		assertThrows(CreditCardNotFoundException.class, () -> {
			paymentService.createPayment(invalidRequest);
		});

		verify(userRepository).findByCreditCardNumber(INVALID_CREDIT_CARD);
		verify(paymentRepository, never()).save(any(Payment.class));
	}

	private static User buildValidUser() {
		return User.builder()
				.id(VALID_USER_ID)
				.username(VALID_USERNAME)
				.email(VALID_EMAIL)
				.dateOfBirth(VALID_DATE_OF_BIRTH)
				.creditCardNumber(VALID_CREDIT_CARD)
				.build();
	}

	private static Payment buildValidPayment(User user) {
		return Payment.builder()
				.id(VALID_PAYMENT_ID)
				.user(user)
				.creditCardNumber(VALID_CREDIT_CARD)
				.amount(VALID_AMOUNT)
				.createdAt(OffsetDateTime.now(ZoneOffset.UTC))
				.build();
	}

	private static PaymentRequest buildValidPaymentRequest() {
		return new PaymentRequest(VALID_CREDIT_CARD, VALID_AMOUNT);
	}

	private static PaymentRequest buildInvalidPaymentRequest() {
		return new PaymentRequest(INVALID_CREDIT_CARD, VALID_AMOUNT);
	}

}

