package com.subroai.service;

import com.subroai.model.Claim;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SubrogationScoringServiceTest {

    @Test
    void shouldScoreStrongSubrogationCandidateHighly() {
        Claim claim = new Claim();
        claim.setClaimNumber("CLM-1001");
        claim.setLossDescription("Rear-end collision with delivery truck");
        claim.setLiabilityIndicator("THIRD_PARTY");
        claim.setThirdPartyInvolved(true);
        claim.setSeverityLevel("HIGH");
        claim.setEstimatedLossAmount(180000.0);

        SubrogationScoringService service = new SubrogationScoringService();
        var assessment = service.assess(claim);

        assertTrue(assessment.score() >= 80);
        assertTrue(assessment.score() <= 100);
        assertTrue(assessment.reasoning().contains("third-party"));
        assertEquals("ESCALATE", assessment.recommendedAction());
    }

    @Test
    void shouldGiveEveryClaimAtLeastABaselineScore() {
        Claim claim = new Claim();
        claim.setClaimNumber("CLM-1002");
        claim.setLossDescription("General property damage");
        claim.setLiabilityIndicator("UNKNOWN");
        claim.setThirdPartyInvolved(false);
        claim.setSeverityLevel("LOW");
        claim.setEstimatedLossAmount(5000.0);

        SubrogationScoringService service = new SubrogationScoringService();
        var assessment = service.assess(claim);

        assertTrue(assessment.score() >= 10);
        assertTrue(assessment.score() <= 100);
        assertEquals("MONITOR", assessment.recommendedAction());
    }
}
