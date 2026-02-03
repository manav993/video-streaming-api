package com.reply.streaming.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record PaymentRequest(
@NotBlank(message = "Credit card number is required")
@Pattern(regexp = "^\\d{16}$", message = "Credit card must be exactly 16 digits")
String creditCardNumber,

@NotNull(message = "Amount is required")
@Positive(message = "Amount must be positive")
BigDecimal amount
) {
}


