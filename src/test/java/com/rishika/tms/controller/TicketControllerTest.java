package com.rishika.tms.controller;

import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = TicketController.class)
public class TicketControllerTest {

    @Autowired
    private MockMvc mockMvc;

    //MockMvc simulates HTTP requests without starting real server. It allows testing controller logic in isolation.
    @Test
    void pingShouldReturn200() throws Exception {
        mockMvc.perform(get("/api/v1/tickets/ping"))
                .andExpect(status().isOk());

    }
}
