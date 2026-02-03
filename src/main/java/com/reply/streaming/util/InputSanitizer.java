package com.reply.streaming.util;

import java.util.Locale;
import org.springframework.stereotype.Component;

/**
 * Utility class for sanitizing and normalizing user inputs.
 * Centralizes all input sanitization logic to ensure consistency across the application.
 */
@Component
public class InputSanitizer {

	/**
	 * Trims whitespace from input.
	 *
	 * @param input the string to trim
	 * @return trimmed string, or null if input is null
	 */
	public String trim(String input) {
		return input != null ? input.trim() : null;
	}

	/**
	 * Normalizes email: trims whitespace and converts to lowercase.
	 * Uses default locale for lowercase conversion.
	 *
	 * @param email the email to normalize
	 * @return normalized email, or null if input is null
	 */
	public String normalizeEmail(String email) {
		return email != null ? email.trim().toLowerCase() : null;
	}

	/**
	 * Normalizes username: trims whitespace and converts to lowercase using ROOT locale.
	 * Uses Locale.ROOT to avoid locale-specific issues (e.g., Turkish 'I' → 'ı').
	 *
	 * @param username the username to normalize
	 * @return normalized username, or null if input is null
	 */
	public String normalizeUsername(String username) {
		if (username == null) {
			return null;
		}
		return username.trim().toLowerCase(Locale.ROOT);
	}

	/**
	 * Trims whitespace and converts empty/blank strings to null.
	 * Useful for optional fields where empty string should be treated as "no value".
	 *
	 * <p>Examples:
	 * <ul>
	 *   <li>"  abc  " → "abc"</li>
	 *   <li>"   " → null</li>
	 *   <li>"" → null</li>
	 *   <li>null → null</li>
	 * </ul>
	 *
	 * @param value the string to process
	 * @return trimmed string, or null if input is null/empty/whitespace-only
	 */
	public String trimToNull(String value) {
		if (value == null) {
			return null;
		}
		String trimmed = value.trim();
		return trimmed.isEmpty() ? null : trimmed;
	}
}



