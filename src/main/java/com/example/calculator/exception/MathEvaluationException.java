package com.example.calculator.exception;

public class MathEvaluationException extends RuntimeException {

    public MathEvaluationException(String message) {
        super(message);
    }

    public MathEvaluationException(String message, Throwable cause) {
        super(message, cause);
    }
}
