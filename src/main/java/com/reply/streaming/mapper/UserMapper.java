package com.reply.streaming.mapper;

import com.reply.streaming.dto.UserRegistrationRequest;
import com.reply.streaming.dto.UserResponse;
import com.reply.streaming.model.User;
import com.reply.streaming.util.CreditCardMasker;
import java.util.Locale;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

	public UserResponse toResponse(User user) {
		if (user == null) {
			return null;
		}
		return new UserResponse(
				user.getId(),
				user.getUsername(),
				user.getEmail(),
				user.getDateOfBirth(),
				CreditCardMasker.mask(user.getCreditCardNumber())
		);
	}

	public User toEntity(UserRegistrationRequest request, String passwordHash) {
		if (request == null) {
			return null;
		}
		return User.builder()
				.username(normalizeUsername(request.username()))
				.passwordHash(passwordHash)
				.email(trimRequired(request.email()))
				.dateOfBirth(request.dateOfBirth())
				.creditCardNumber(trimToNull(request.creditCardNumber()))
				.build();
	}

	private static String normalizeUsername(String username) {
		if (username == null) {
			return null;
		}
		return username.trim().toLowerCase(Locale.ROOT);
	}

	private static String trimRequired(String value) {
		return value == null ? null : value.trim();
	}

	private static String trimToNull(String value) {
		if (value == null) {
			return null;
		}
		String trimmed = value.trim();
		return trimmed.isEmpty() ? null : trimmed;
	}
}



