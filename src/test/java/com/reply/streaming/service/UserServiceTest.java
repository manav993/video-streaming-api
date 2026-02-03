package com.reply.streaming.service;

import com.reply.streaming.dto.UserRegistrationRequest;
import com.reply.streaming.dto.UserResponse;
import com.reply.streaming.exception.InvalidFilterException;
import com.reply.streaming.exception.UnderageException;
import com.reply.streaming.mapper.UserMapper;
import com.reply.streaming.model.User;
import com.reply.streaming.repository.UserRepository;
import com.reply.streaming.util.InputSanitizer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
	private static final Long VALID_USER_ID = 1L;
	private static final String VALID_USERNAME = "testuser";
	private static final String VALID_PASSWORD = "Password123";
	private static final String VALID_PASSWORD_HASH = "hashedPassword";
	private static final String VALID_EMAIL = "test@example.com";
	private static final LocalDate VALID_DATE_OF_BIRTH = LocalDate.of(1990, 1, 1);
	private static final String VALID_CREDIT_CARD = "1234567812345678";
	private static final String MASKED_CREDIT_CARD = "****5678";

	@Mock
	private UserRepository userRepository;

	@Mock
	private PasswordEncoder passwordEncoder;

	@InjectMocks
	private UserService userService;

	@Spy
	private UserMapper userMapper = new UserMapper();

	@Spy
	private InputSanitizer inputSanitizer = new InputSanitizer();

	private UserRegistrationRequest validRequest;
	private User savedUser;

	@BeforeEach
	void setUp() {
		validRequest = buildValidUserRequest();
		savedUser = buildValidUser();
	}

	@Test
	void shouldRegisterUserSuccessfullyWithValidData() {
		// Arrange
		when(passwordEncoder.encode(VALID_PASSWORD)).thenReturn(VALID_PASSWORD_HASH);
		when(userRepository.save(any(User.class))).thenReturn(savedUser);

		// Act
		UserResponse response = userService.registerUser(validRequest);

		// Assert
		assertNotNull(response);
		assertEquals(VALID_USER_ID, response.id());
		assertEquals(VALID_USERNAME, response.username());
		assertEquals(VALID_EMAIL, response.email());
		assertEquals(VALID_DATE_OF_BIRTH, response.dateOfBirth());
		assertEquals(MASKED_CREDIT_CARD, response.creditCardNumber()); // Masked!

		verify(passwordEncoder).encode(VALID_PASSWORD);
		verify(userRepository).save(any(User.class));
	}

	@Test
	void shouldMaskCreditCardInAllResponses() {
		// Arrange
		when(passwordEncoder.encode(anyString())).thenReturn(VALID_PASSWORD_HASH);
		when(userRepository.save(any(User.class))).thenReturn(savedUser);

		// Act
		UserResponse response = userService.registerUser(validRequest);

		// Assert
		assertEquals(MASKED_CREDIT_CARD, response.creditCardNumber());
	}

	@Test
	void shouldThrowDuplicateUsernameExceptionWhenUsernameExists() {
		// Arrange
		when(passwordEncoder.encode(anyString())).thenReturn(VALID_PASSWORD_HASH);
		when(userRepository.save(any(User.class))).thenThrow(
				new DataIntegrityViolationException("uk_users_username")
		);

		// Act & Assert
		assertThrows(DataIntegrityViolationException.class, () -> {
			userService.registerUser(validRequest);
		});

		verify(userRepository).save(any(User.class));
	}

	@Test
	void shouldThrowUnderageExceptionWhenUserIsUnderage() {
		// Arrange
		UserRegistrationRequest underageRequest = buildUnderageUserRequest();

		// Act & Assert
		assertThrows(UnderageException.class, () -> {
			userService.registerUser(underageRequest);
		});

		verify(userRepository, never()).save(any(User.class));
	}

	@Test
	void shouldReturnAllUsersWhenNoFilterProvided() {
		// Arrange
		List<User> users = List.of(savedUser);
		when(userRepository.findAll()).thenReturn(users);

		// Act
		List<UserResponse> responses = userService.listUsers(Optional.empty());

		// Assert
		assertEquals(1, responses.size());
		assertEquals(MASKED_CREDIT_CARD, responses.get(0).creditCardNumber());
		verify(userRepository).findAll();
	}

	@Test
	void shouldThrowInvalidFilterExceptionWhenFilterIsInvalid() {
		// Act & Assert
		assertThrows(InvalidFilterException.class, () -> {
			userService.listUsers(Optional.of("invalid"));
		});
	}

	private static UserRegistrationRequest buildValidUserRequest() {
		return new UserRegistrationRequest(
				"TestUser",
				VALID_PASSWORD,
				VALID_EMAIL,
				VALID_DATE_OF_BIRTH,
				VALID_CREDIT_CARD
		);
	}

	private static UserRegistrationRequest buildUnderageUserRequest() {
		return new UserRegistrationRequest(
				"YoungUser",
				VALID_PASSWORD,
				"young@example.com",
				LocalDate.now().minusYears(17),
				VALID_CREDIT_CARD
		);
	}

	private static User buildValidUser() {
		return User.builder()
				.id(VALID_USER_ID)
				.username(VALID_USERNAME)
				.passwordHash(VALID_PASSWORD_HASH)
				.email(VALID_EMAIL)
				.dateOfBirth(VALID_DATE_OF_BIRTH)
				.creditCardNumber(VALID_CREDIT_CARD)
				.build();
	}
}

