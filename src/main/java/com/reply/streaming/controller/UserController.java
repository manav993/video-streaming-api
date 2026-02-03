package com.reply.streaming.controller;

import com.reply.streaming.dto.UserRegistrationRequest;
import com.reply.streaming.dto.UserResponse;
import com.reply.streaming.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
	private final UserService userService;
	public UserController(UserService userService)
	{
		this.userService = userService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public UserResponse registerUser(@Valid @RequestBody UserRegistrationRequest request) {
		return userService.registerUser(request);
	}

	@GetMapping
	public List<UserResponse> listUsers(@RequestParam(name = "creditCard", required = false) String creditCard) {
		return userService.listUsers(Optional.ofNullable(creditCard));
	}
}



