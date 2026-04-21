package com.FraudSystem.Controller;

import com.FraudSystem.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import com.FraudSystem.controller.TransactionController;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransactionController.class)
public class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TransactionService service;

    @Test
    void testGetTransactions() throws Exception {
        Mockito.when(service.getUserTransactions(1L)).thenReturn(List.of());

        mockMvc.perform(get("/api/transactions/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetFraudTransactions() throws Exception {
        Mockito.when(service.getFraudTransactions()).thenReturn(List.of());

        mockMvc.perform(get("/api/fraud"))
                .andExpect(status().isOk());
    }
}
