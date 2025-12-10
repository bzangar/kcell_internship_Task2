package com.example.calculator.dto;

import java.util.Map;

public class ExpressionResponse {

    private String expression;
    private Map<String, Double> variables;
    private Double result;

    public ExpressionResponse() {
    }

    public ExpressionResponse(String expression, Map<String, Double> variables, Double result) {
        this.expression = expression;
        this.variables = variables;
        this.result = result;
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

    public Double getResult() {
        return result;
    }

    public void setResult(Double result) {
        this.result = result;
    }
}
