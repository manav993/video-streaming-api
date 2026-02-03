package com.reply.streaming.service;

import com.reply.streaming.dto.UserRegistrationRequest;
import com.reply.streaming.dto.UserResponse;
import com.reply.streaming.exception.InvalidFilterException;
import com.reply.streaming.exception.UnderageException;
import com.reply.streaming.model.User;
import com.reply.streaming.mapper.UserMapper;
import com.reply.streaming.repository.UserRepository;
import com.reply.streaming.util.InputSanitizer;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	private final UserMapper userMapper;
	private final InputSanitizer inputSanitizer;

	public UserService(UserRepository userRepository,
			PasswordEncoder passwordEncoder,
			UserMapper userMapper,
			InputSanitizer inputSanitizer) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.userMapper = userMapper;
		this.inputSanitizer = inputSanitizer;
	}

	@Transactional
	public UserResponse registerUser(UserRegistrationRequest request) {
		// Sanitize inputs
		String username = inputSanitizer.trim(request.username());
		username = username != null ? username.toLowerCase() : null;
		String email = inputSanitizer.normalizeEmail(request.email());
		String creditCard = inputSanitizer.trim(request.creditCardNumber());

		UserRegistrationRequest sanitizedRequest = new UserRegistrationRequest(
				username,
				request.password(),
				email,
				request.dateOfBirth(),
				creditCard
		);

		// Validate age before attempting to save
		LocalDate dob = sanitizedRequest.dateOfBirth();
		if (!isAtLeast18YearsOld(dob)) {
			throw new UnderageException("User must be at least 18 years old");
		}

		String passwordHash = passwordEncoder.encode(sanitizedRequest.password());
		User user = userMapper.toEntity(sanitizedRequest, passwordHash);

		User saved = userRepository.save(user);
		return userMapper.toResponse(saved);
	}

	@Transactional(readOnly = true)
	public List<UserResponse> listUsers(Optional<String> creditCardFilter) {
		String filter = inputSanitizer.trim(creditCardFilter.orElse(null));
		Optional<String> sanitizedFilter = Optional.ofNullable(filter);
		List<User> users;
		if (sanitizedFilter.isEmpty()) {
			users = userRepository.findAll();
		} else if ("yes".equalsIgnoreCase(sanitizedFilter.get())) {
			users = userRepository.findAllByCreditCardNumberIsNotNull();
		} else if ("no".equalsIgnoreCase(sanitizedFilter.get())) {
			users = userRepository.findAllByCreditCardNumberIsNull();
		} else {
			throw new InvalidFilterException("creditCard must be Yes or No");
		}

		return users.stream()
				.map(userMapper::toResponse)
				.toList();
	}

	/**
	 * Checks if a person is at least 18 years old based on their date of birth.
	 * Fixed to handle edge cases correctly.
	 */
	private static boolean isAtLeast18YearsOld(LocalDate dateOfBirth) {
		if (dateOfBirth == null) {
			return false;
		}
		LocalDate today = LocalDate.now();
		LocalDate adultDate = dateOfBirth.plusYears(18);
		return !today.isBefore(adultDate);
	}

}




