package com.subroai.controller;

import com.subroai.model.Claim;
import com.subroai.repository.ClaimRepository;
import com.subroai.service.SubrogationScoringService;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ClaimController {

    private final ClaimRepository claimRepository;
    private final SubrogationScoringService scoringService;

    public ClaimController(ClaimRepository claimRepository, SubrogationScoringService scoringService) {
        this.claimRepository = claimRepository;
        this.scoringService = scoringService;
    }

    @GetMapping("/")
    public String home(Model model) {
        ensureDemoClaims();
        List<Claim> claims = claimRepository.findAll();
        claims.sort((a, b) -> Integer.compare(
                scoringService.assess(b).score(),
                scoringService.assess(a).score()));
        model.addAttribute("claims", claims);
        model.addAttribute("topClaim", claims.isEmpty() ? null : claims.get(0));
        return "index";
    }

    @PostMapping("/claims")
    @Transactional
    public String createClaim(@ModelAttribute Claim claim) {
        claim.setStatus("NEW");
        if (claim.getClaimNumber() == null || claim.getClaimNumber().isBlank()) {
            claim.setClaimNumber(generateClaimNumber());
        }
        claimRepository.save(claim);
        return "redirect:/";
    }

    private String generateClaimNumber() {
        long count = claimRepository.count() + 1;
        return String.format("CLM-%d", 1000 + count);
    }

    @GetMapping("/claims/{id}")
    public String claimDetail(@PathVariable Long id, Model model) {
        ensureDemoClaims();
        Claim claim = claimRepository.findById(id).orElseGet(() -> claimRepository.findAll().stream().findFirst().orElse(null));
        if (claim == null) {
            return "redirect:/";
        }
        var assessment = scoringService.assess(claim);
        model.addAttribute("claim", claim);
        model.addAttribute("assessment", assessment);
        return "claim-detail";
    }

    private void ensureDemoClaims() {
        if (claimRepository.count() > 0) {
            return;
        }

        Claim one = new Claim();
        one.setClaimNumber("CLM-1001");
        one.setClaimantName("A. Patel");
        one.setLossDate("2026-06-01");
        one.setLossDescription("Rear-end collision with delivery truck");
        one.setLiabilityIndicator("THIRD_PARTY");
        one.setThirdPartyInvolved(true);
        one.setThirdPartyName("BlueStar Logistics Ltd");
        one.setThirdPartyPolicyNumber("POL-88421");
        one.setThirdPartyContact("claims@bluestarlogistics.com");
        one.setSeverityLevel("HIGH");
        one.setEstimatedLossAmount(180000.0);
        one.setStatus("NEW");
        claimRepository.save(one);

        Claim two = new Claim();
        two.setClaimNumber("CLM-1002");
        two.setClaimantName("M. Chen");
        two.setLossDate("2026-06-03");
        two.setLossDescription("Slip and fall in retail store");
        two.setLiabilityIndicator("NO_FAULT");
        two.setThirdPartyInvolved(false);
        two.setSeverityLevel("MEDIUM");
        two.setEstimatedLossAmount(42000.0);
        two.setStatus("NEW");
        claimRepository.save(two);

        Claim three = new Claim();
        three.setClaimNumber("CLM-1003");
        three.setClaimantName("R. Gomez");
        three.setLossDate("2026-06-05");
        three.setLossDescription("Vehicle impact involving utility pole");
        three.setLiabilityIndicator("THIRD_PARTY");
        three.setThirdPartyInvolved(true);
        three.setThirdPartyName("Metro Transit Services");
        three.setThirdPartyPolicyNumber("POL-77312");
        three.setThirdPartyContact("triage@metrotransit.com");
        three.setSeverityLevel("HIGH");
        three.setEstimatedLossAmount(210000.0);
        three.setStatus("NEW");
        claimRepository.save(three);
    }
}
