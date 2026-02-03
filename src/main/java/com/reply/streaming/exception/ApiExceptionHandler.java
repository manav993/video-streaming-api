package com.reply.streaming.exception;

import jakarta.validation.ConstraintViolationException;
import java.util.Locale;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class ApiExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
		FieldError firstError = ex.getBindingResult().getFieldErrors().stream().findFirst().orElse(null);
		String message = firstError != null && firstError.getDefaultMessage() != null
				? firstError.getDefaultMessage()
				: "Validation failed";
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError(message));
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiError> handleConstraintViolation(ConstraintViolationException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError("Validation failed"));
	}

	@ExceptionHandler(UnderageException.class)
	public ResponseEntity<ApiError> handleUnderage(UnderageException ex) {
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ApiError(ex.getMessage()));
	}

	@ExceptionHandler(DuplicateUsernameException.class)
	public ResponseEntity<ApiError> handleDuplicateUsername(DuplicateUsernameException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiError(ex.getMessage()));
	}

	@ExceptionHandler(CreditCardNotFoundException.class)
	public ResponseEntity<ApiError> handleCardNotFound(CreditCardNotFoundException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError(ex.getMessage()));
	}

	@ExceptionHandler(InvalidFilterException.class)
	public ResponseEntity<ApiError> handleInvalidFilter(InvalidFilterException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError(ex.getMessage()));
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException ex) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiError(ex.getMessage()));
	}

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ApiError> handleIntegrity(DataIntegrityViolationException ex) {
		String message = ex.getMostSpecificCause() != null
				? ex.getMostSpecificCause().getMessage()
				: "";
		String normalizedMessage = message.toLowerCase(Locale.ROOT);
		
		if (normalizedMessage.contains("uq_users_username")) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body(new ApiError("Username already exists"));
		}
		
		if (normalizedMessage.contains("uq_users_email")) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body(new ApiError("Email already registered"));
		}
		
		if (normalizedMessage.contains("uq_users_credit_card")) {
			return ResponseEntity.status(HttpStatus.CONFLICT)
					.body(new ApiError("Credit card already registered"));
		}

		if (normalizedMessage.contains("chk_users_adult")) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN)
					.body(new ApiError("User must be at least 18 years old"));
		}

		if (normalizedMessage.contains("chk_payments_amount_positive")) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(new ApiError("Payment amount must be positive"));
		}
		
		log.error("Unexpected data integrity violation: {}", message);
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(new ApiError("Data integrity violation"));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGenericException(Exception ex) {
		log.error("Unexpected error occurred", ex);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new ApiError("An unexpected error occurred. Please try again later."));
	}
}
