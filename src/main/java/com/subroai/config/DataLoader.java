package com.subroai.config;

import com.subroai.model.Claim;
import com.subroai.repository.ClaimRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadClaims(ClaimRepository claimRepository) {
        return args -> {
            claimRepository.deleteAll();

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
        };
    }
}
