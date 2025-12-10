package com.example.calculator.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ExpressionControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Evaluates expression successfully")
    void evaluateExpressionSuccess() throws Exception {
        String payload = """
                {
                  "expression": "x + y",
                  "variables": {
                    "x": 5,
                    "y": 4
                  }
                }
                """;

        mockMvc.perform(post("/api/v1/expressions/evaluate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(9.0));
    }

    @Test
    @DisplayName("Returns validation error for empty expression")
    void validationErrorForEmptyExpression() throws Exception {
        String payload = """
                {
                  "expression": "",
                  "variables": {
                    "x": 1
                  }
                }
                """;

        mockMvc.perform(post("/api/v1/expressions/evaluate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Validation failed"))
                .andExpect(jsonPath("$.errors[0]").value("expression must not be blank"));
    }

    @Test
    @DisplayName("Returns error for missing variable")
    void errorForUnknownVariable() throws Exception {
        String payload = """
                {
                  "expression": "x + y",
                  "variables": {
                    "x": 5
                  }
                }
                """;

        mockMvc.perform(post("/api/v1/expressions/evaluate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Unknown variable in expression"))
                .andExpect(jsonPath("$.details").value("Variable 'y' not provided"));
    }

    @Test
    @DisplayName("Returns math error for division by zero")
    void errorForDivisionByZero() throws Exception {
        String payload = """
                {
                  "expression": "x / y",
                  "variables": {
                    "x": 10,
                    "y": 0
                  }
                }
                """;

        mockMvc.perform(post("/api/v1/expressions/evaluate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Math error"))
                .andExpect(jsonPath("$.details").value("Division by zero"));
    }
}
