package com.example.calculator.service;

import com.example.calculator.exception.ExpressionParseException;
import com.example.calculator.exception.MathEvaluationException;
import com.example.calculator.exception.UnknownVariableException;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class ExpressionService {

    public double evaluate(String expression, Map<String, Double> variables) {
        Expression compiledExpression = buildExpression(expression, variables);
        Set<String> requiredVariables = compiledExpression.getVariableNames();

        for (String variable : requiredVariables) {
            if (variables == null || !variables.containsKey(variable) || variables.get(variable) == null) {
                throw new UnknownVariableException("Variable '" + variable + "' not provided");
            }
            compiledExpression.setVariable(variable, variables.get(variable));
        }

        try {
            double result = compiledExpression.evaluate();
            if (Double.isNaN(result) || Double.isInfinite(result)) {
                throw new MathEvaluationException("Division by zero");
            }
            return result;
        } catch (ArithmeticException ex) {
            throw new MathEvaluationException("Division by zero", ex);
        }
    }

    private Expression buildExpression(String expression, Map<String, Double> variables) {
        try {
            ExpressionBuilder builder = new ExpressionBuilder(expression);
            if (variables != null && !variables.isEmpty()) {
                builder = builder.variables(variables.keySet());
            }
            return builder.build();
        } catch (IllegalArgumentException ex) {
            String message = ex.getMessage();
            if (message != null && message.startsWith("Unknown function or variable")) {
                String variableName = extractVariableName(message);
                throw new UnknownVariableException("Variable '" + variableName + "' not provided");
            }
            throw new ExpressionParseException(ex.getMessage(), ex);
        }
    }

    private String extractVariableName(String errorMessage) {
        int start = errorMessage.indexOf('\'');
        int end = errorMessage.indexOf('\'', start + 1);
        if (start >= 0 && end > start) {
            return errorMessage.substring(start + 1, end);
        }
        return "unknown";
    }
}
