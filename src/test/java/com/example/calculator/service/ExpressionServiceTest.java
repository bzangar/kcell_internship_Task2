package com.example.calculator.service;

import com.example.calculator.exception.MathEvaluationException;
import com.example.calculator.exception.UnknownVariableException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExpressionServiceTest {

    private ExpressionService expressionService;

    @BeforeEach
    void setUp() {
        expressionService = new ExpressionService();
    }

    @Test
    void evaluatesSimpleAddition() {
        double result = expressionService.evaluate("x + y", Map.of("x", 5.0, "y", 4.0));
        assertEquals(9.0, result);
    }

    @Test
    void evaluatesExpressionWithParentheses() {
        double result = expressionService.evaluate("x * (y + 2)", Map.of("x", 3.0, "y", 4.0));
        assertEquals(18.0, result);
    }

    @Test
    void evaluatesDivision() {
        double result = expressionService.evaluate("x / y", Map.of("x", 10.0, "y", 2.0));
        assertEquals(5.0, result);
    }

    @Test
    void throwsOnUnknownVariable() {
        assertThrows(UnknownVariableException.class,
                () -> expressionService.evaluate("x + y", Map.of("x", 1.0)));
    }

    @Test
    void throwsOnDivisionByZero() {
        assertThrows(MathEvaluationException.class,
                () -> expressionService.evaluate("x / y", Map.of("x", 10.0, "y", 0.0)));
    }
}
