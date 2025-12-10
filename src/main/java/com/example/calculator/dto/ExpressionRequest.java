package com.example.calculator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Map;

public class ExpressionRequest {

    @NotBlank(message = "expression must not be blank")
    private String expression;

    @NotNull(message = "variables must not be null")
    private Map<String, Double> variables;

    public ExpressionRequest() {
    }

    public ExpressionRequest(String expression, Map<String, Double> variables) {
        this.expression = expression;
        this.variables = variables;
    }

    public String getExpression() {
        return expression;
    }

    public void setExpression(String expression) {
        this.expression = expression;
    }

    public Map<String, Double> getVariables() {
        return variables;
    }

    public void setVariables(Map<String, Double> variables) {
        this.variables = variables;
    }
}
