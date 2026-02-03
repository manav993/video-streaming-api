package com.reply.streaming.repository;

import com.reply.streaming.model.User;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
	boolean existsByUsername(String username);

	Optional<User> findByUsername(String username);

	Optional<User> findByCreditCardNumber(String creditCardNumber);

	List<User> findAllByCreditCardNumberIsNull();

	List<User> findAllByCreditCardNumberIsNotNull();
}





