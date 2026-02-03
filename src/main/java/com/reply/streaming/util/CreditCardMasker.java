package com.reply.streaming.util;

/**
 * Utility class for masking credit card numbers to protect sensitive data.
 * Only the last 4 digits are shown in masked format.
 */
public final class CreditCardMasker {

	private static final int CREDIT_CARD_LENGTH = 16;
	private static final int VISIBLE_DIGITS = 4;
	private static final String MASK_PREFIX = "****";

	private CreditCardMasker() {
		throw new UnsupportedOperationException("Utility class cannot be instantiated");
	}

	/**
	 * Masks a credit card number showing only the last 4 digits.
	 *
	 * @param cardNumber 16-digit credit card number
	 * @return masked card number (e.g., "****5678") or null if input is invalid
	 */
	public static String mask(String cardNumber) {
		if (cardNumber == null || cardNumber.length() != CREDIT_CARD_LENGTH) {
			return null;
		}
		return MASK_PREFIX + cardNumber.substring(CREDIT_CARD_LENGTH - VISIBLE_DIGITS);
	}

	/**
	 * Extracts the last 4 digits from a credit card number.
	 *
	 * @param cardNumber 16-digit credit card number
	 * @return last 4 digits or null if input is invalid
	 */
	public static String getLastFourDigits(String cardNumber) {
		if (cardNumber == null || cardNumber.length() != CREDIT_CARD_LENGTH) {
			return null;
		}
		return cardNumber.substring(CREDIT_CARD_LENGTH - VISIBLE_DIGITS);
	}
}

