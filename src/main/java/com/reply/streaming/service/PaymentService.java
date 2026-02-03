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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {
	private final UserRepository userRepository;
	private final PaymentRepository paymentRepository;
	private final PaymentMapper paymentMapper;
	private final InputSanitizer inputSanitizer;

	public PaymentService(UserRepository userRepository,
			PaymentRepository paymentRepository,
			PaymentMapper paymentMapper,
			InputSanitizer inputSanitizer) {
		this.userRepository = userRepository;
		this.paymentRepository = paymentRepository;
		this.paymentMapper = paymentMapper;
		this.inputSanitizer = inputSanitizer;
	}

	@Transactional
	public PaymentResponse createPayment(PaymentRequest request) {
		// Fix NPE: validate and trim credit card number
		String creditCardNumber = inputSanitizer.trim(request.creditCardNumber());
		if (creditCardNumber == null || creditCardNumber.isBlank()) {
			throw new IllegalArgumentException("Credit card number is required");
		}
		
		User user = userRepository.findByCreditCardNumber(creditCardNumber)
				.orElseThrow(() -> new CreditCardNotFoundException("Credit card not registered"));

		Payment payment = paymentMapper.toEntity(request, user);

		Payment saved = paymentRepository.save(payment);
		return paymentMapper.toResponse(saved);
	}
}



