package com.example.calculator.exception;

public class ExpressionParseException extends RuntimeException {

    public ExpressionParseException(String message, Throwable cause) {
        super(message, cause);
    }

    public ExpressionParseException(String message) {
        super(message);
    }
}
