package com.reply.streaming.dto;

import java.time.LocalDate;

public record UserResponse(
		Long id,
		String username,
		String email,
		LocalDate dateOfBirth,
		String creditCardNumber
) {
}





