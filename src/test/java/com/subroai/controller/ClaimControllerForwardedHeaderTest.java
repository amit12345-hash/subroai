package com.subroai.controller;

import com.subroai.repository.ClaimRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ClaimControllerForwardedHeaderTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ClaimRepository claimRepository;

    @BeforeEach
    void setUp() {
        claimRepository.deleteAll();
    }

    @Test
    void createClaimRedirectUsesForwardedHostAndScheme() throws Exception {
        mockMvc.perform(post("/claims")
                        .header("X-Forwarded-Proto", "https")
                        .header("X-Forwarded-Host", "orange-computing-machine-r77gxrxpv5vqhpx47-8080.app.github.dev")
                        .param("claimantName", "A. Patel")
                        .param("lossDescription", "Rear-end collision")
                        .param("liabilityIndicator", "THIRD_PARTY")
                        .param("severityLevel", "HIGH")
                        .param("estimatedLossAmount", "180000"))
                .andExpect(status().is3xxRedirection())
                .andExpect(header().string("Location", containsString("https://orange-computing-machine-r77gxrxpv5vqhpx47-8080.app.github.dev/")));
    }
}
