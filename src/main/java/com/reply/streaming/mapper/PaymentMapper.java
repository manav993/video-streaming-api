package com.reply.streaming.mapper;

import com.reply.streaming.dto.PaymentRequest;
import com.reply.streaming.dto.PaymentResponse;
import com.reply.streaming.model.Payment;
import com.reply.streaming.model.User;
import com.reply.streaming.util.CreditCardMasker;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

	public PaymentResponse toResponse(Payment payment) {
		if (payment == null) {
			return null;
		}
		String username = payment.getUser() != null ? payment.getUser().getUsername() : null;
		OffsetDateTime createdAt = payment.getCreatedAt() == null
				? null
				: payment.getCreatedAt().withOffsetSameInstant(ZoneOffset.UTC);
		return new PaymentResponse(
				payment.getId(),
				payment.getUser() != null ? payment.getUser().getId() : null,
				username,
				CreditCardMasker.mask(payment.getCreditCardNumber()),
				payment.getAmount(),
				createdAt
		);
	}

	public Payment toEntity(PaymentRequest request, User user) {
		if (request == null) {
			return null;
		}
		return Payment.builder()
				.user(user)
				.creditCardNumber(trimRequired(request.creditCardNumber()))
				.amount(request.amount())
				.createdAt(OffsetDateTime.now(ZoneOffset.UTC))
				.build();
	}

	private static String trimRequired(String value) {
		return value == null ? null : value.trim();
	}
}



