package com.example.matching.exception;

import java.util.List;
import java.util.Objects;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler({RuntimeException.class})
	public ResponseEntity<ErrorModel> handleRuntimeException(RuntimeException exception) {
		return ResponseEntity
			.status(HttpStatus.INTERNAL_SERVER_ERROR)
			.body(createError("Internal Error", List.of(exception.getMessage())));
	}

	@ExceptionHandler({MatchingException.class})
	public ResponseEntity<ErrorModel> handleRequestMatchingException(MatchingException exception) {
		return ResponseEntity
			.status(HttpStatus.BAD_REQUEST)
			.body(createError(exception.getMessage(), List.of()));
	}

	@ExceptionHandler({ConstraintViolationException.class})
	public ResponseEntity<ErrorModel> handleConstraintViolationException(
		ConstraintViolationException exception) {
		return ResponseEntity
			.status(HttpStatus.BAD_REQUEST)
			.body(createError(exception.getConstraintName(),  List.of(exception.getMessage())));
	}

	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ErrorModel> handleMissingServletRequestParameterException(
		MissingServletRequestParameterException exception) {
		return new ResponseEntity<>(createError("Missing request parameter", List.of(
			Objects.requireNonNull(exception.getBody().getDetail()))),
			new HttpHeaders(),
			HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorModel> handleMethodArgumentNotValidException(
		MethodArgumentNotValidException ex) {
		List<String> errors = ex.getBindingResult().getFieldErrors()
			.stream().map(FieldError::getField).toList();
		return new ResponseEntity<>(createError("Missing method argument", errors),
			new HttpHeaders(),
			HttpStatus.BAD_REQUEST);
	}

	private ErrorModel createError(String message, List<String> errors) {
		return new ErrorModel(message, errors);
	}
}
