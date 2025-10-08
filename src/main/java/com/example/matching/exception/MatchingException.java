package com.example.matching.exception;

import lombok.Getter;

@Getter
public class MatchingException extends RuntimeException {

	private String message;

	public MatchingException(String message) {
		super(message);
		this.message = message;
	}
}
