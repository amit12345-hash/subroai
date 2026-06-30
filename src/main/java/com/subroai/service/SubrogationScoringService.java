package com.subroai.service;

import com.subroai.model.Claim;
import org.springframework.stereotype.Service;

@Service
public class SubrogationScoringService {

    public Assessment assess(Claim claim) {
        int score = 10;
        StringBuilder reasoning = new StringBuilder();
        reasoning.append("Baseline review score assigned for initial triage. ");

        if (claim.getLiabilityIndicator() != null && claim.getLiabilityIndicator().contains("THIRD")) {
            score += 30;
            reasoning.append("Strong third-party liability signal. ");
        }

        if (claim.isThirdPartyInvolved()) {
            score += 20;
            reasoning.append("The claim indicates a clear external party may be responsible. ");
        }

        if ("HIGH".equalsIgnoreCase(claim.getSeverityLevel())) {
            score += 20;
            reasoning.append("High severity increases the value of a successful recovery. ");
        } else if ("MEDIUM".equalsIgnoreCase(claim.getSeverityLevel())) {
            score += 10;
            reasoning.append("Medium severity suggests a moderate recovery opportunity. ");
        }

        if (claim.getEstimatedLossAmount() >= 100000) {
            score += 20;
            reasoning.append("The loss size makes this a financially meaningful subrogation opportunity. ");
        } else if (claim.getEstimatedLossAmount() >= 50000) {
            score += 10;
            reasoning.append("The claim amount is meaningful enough to justify a closer review. ");
        }

        if (claim.getLossDescription() != null && claim.getLossDescription().toLowerCase().contains("truck")) {
            score += 10;
            reasoning.append("The incident type points to a strong recovery scenario. ");
        }

        score = Math.min(score, 100);

        String recommendedAction = score >= 80 ? "ESCALATE" : score >= 60 ? "REVIEW" : "MONITOR";
        String priorityLabel = score >= 80 ? "High Priority" : score >= 60 ? "Medium Priority" : "Watch List";
        String summary = buildSummary(claim, score, priorityLabel, recommendedAction);

        return new Assessment(score, priorityLabel, recommendedAction, reasoning.toString().trim(), summary);
    }

    private String buildSummary(Claim claim, int score, String priorityLabel, String recommendedAction) {
        StringBuilder summary = new StringBuilder();
        summary.append("SubroAI flags this claim as ")
                .append(priorityLabel.toLowerCase())
                .append(" because it combines ");

        if (claim.isThirdPartyInvolved()) {
            summary.append("third-party involvement");
        } else {
            summary.append("a need for further review");
        }

        summary.append(" with a potential recovery value of ")
                .append(String.format("₹%.0f", claim.getEstimatedLossAmount()))
                .append(". Suggested next step: ")
                .append(recommendedAction.toLowerCase())
                .append(".");

        return summary.toString();
    }

    public record Assessment(int score, String priorityLabel, String recommendedAction, String reasoning, String summary) {
    }
}
