package com.subroai.controller;

import com.subroai.model.Claim;
import com.subroai.repository.ClaimRepository;
import com.subroai.service.SubrogationScoringService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@WebMvcTest(ClaimController.class)
class ClaimControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClaimRepository claimRepository;

    @MockBean
    private SubrogationScoringService scoringService;

    @Test
    void claimDetailPageRendersWhenClaimExists() throws Exception {
        Claim claim = new Claim();
        claim.setId(1L);
        claim.setClaimNumber("CLM-1001");
        claim.setClaimantName("A. Patel");
        claim.setLossDate("2026-06-01");
        claim.setLossDescription("Rear-end collision");
        claim.setLiabilityIndicator("THIRD_PARTY");
        claim.setThirdPartyInvolved(true);
        claim.setThirdPartyName("BlueStar Logistics");
        claim.setThirdPartyPolicyNumber("POL-123");
        claim.setThirdPartyContact("contact@example.com");
        claim.setSeverityLevel("HIGH");
        claim.setEstimatedLossAmount(180000.0);
        claim.setStatus("NEW");

        when(claimRepository.count()).thenReturn(1L);
        when(claimRepository.findById(1L)).thenReturn(Optional.of(claim));
        when(scoringService.assess(claim)).thenReturn(new SubrogationScoringService.Assessment(100, "High Priority", "ESCALATE", "reason", "summary"));

        mockMvc.perform(get("/claims/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("claim-detail"));
    }

    @Test
    void claimDetailPageFallsBackToFirstClaimWhenIdIsMissing() throws Exception {
        Claim claim = new Claim();
        claim.setId(1L);
        claim.setClaimNumber("CLM-1001");
        claim.setClaimantName("A. Patel");
        claim.setLossDate("2026-06-01");
        claim.setLossDescription("Rear-end collision");
        claim.setLiabilityIndicator("THIRD_PARTY");
        claim.setThirdPartyInvolved(true);
        claim.setThirdPartyName("BlueStar Logistics");
        claim.setThirdPartyPolicyNumber("POL-123");
        claim.setThirdPartyContact("contact@example.com");
        claim.setSeverityLevel("HIGH");
        claim.setEstimatedLossAmount(180000.0);
        claim.setStatus("NEW");

        when(claimRepository.count()).thenReturn(1L);
        when(claimRepository.findById(999L)).thenReturn(Optional.empty());
        when(claimRepository.findAll()).thenReturn(List.of(claim));
        when(scoringService.assess(claim)).thenReturn(new SubrogationScoringService.Assessment(100, "High Priority", "ESCALATE", "reason", "summary"));

        mockMvc.perform(get("/claims/999"))
                .andExpect(status().isOk())
                .andExpect(view().name("claim-detail"));
    }
}
