package com.example.calculator.controller;

import com.example.calculator.dto.ExpressionRequest;
import com.example.calculator.dto.ExpressionResponse;
import com.example.calculator.service.ExpressionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/expressions")
public class ExpressionController {

    private final ExpressionService expressionService;

    public ExpressionController(ExpressionService expressionService) {
        this.expressionService = expressionService;
    }

    @PostMapping("/evaluate")
    public ResponseEntity<ExpressionResponse> evaluate(@Valid @RequestBody ExpressionRequest request) {
        double result = expressionService.evaluate(request.getExpression(), request.getVariables());
        ExpressionResponse response = new ExpressionResponse(request.getExpression(), request.getVariables(), result);
        return ResponseEntity.ok(response);
    }
}
