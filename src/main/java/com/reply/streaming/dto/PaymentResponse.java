package com.reply.streaming.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record PaymentResponse(
		Long id,
		Long userId,
		String username,
		String creditCardNumber,
		BigDecimal amount,
		OffsetDateTime createdAt
) {
}



