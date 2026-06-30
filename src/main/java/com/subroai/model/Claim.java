package com.subroai.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Claim {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String claimNumber;
    private String claimantName;
    private String lossDate;
    private String lossDescription;
    private String liabilityIndicator;
    private boolean thirdPartyInvolved;
    private String thirdPartyName;
    private String thirdPartyPolicyNumber;
    private String thirdPartyContact;
    private String severityLevel;
    private double estimatedLossAmount;
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getClaimNumber() { return claimNumber; }
    public void setClaimNumber(String claimNumber) { this.claimNumber = claimNumber; }

    public String getClaimantName() { return claimantName; }
    public void setClaimantName(String claimantName) { this.claimantName = claimantName; }

    public String getLossDate() { return lossDate; }
    public void setLossDate(String lossDate) { this.lossDate = lossDate; }

    public String getLossDescription() { return lossDescription; }
    public void setLossDescription(String lossDescription) { this.lossDescription = lossDescription; }

    public String getLiabilityIndicator() { return liabilityIndicator; }
    public void setLiabilityIndicator(String liabilityIndicator) { this.liabilityIndicator = liabilityIndicator; }

    public boolean isThirdPartyInvolved() { return thirdPartyInvolved; }
    public void setThirdPartyInvolved(boolean thirdPartyInvolved) { this.thirdPartyInvolved = thirdPartyInvolved; }

    public String getThirdPartyName() { return thirdPartyName; }
    public void setThirdPartyName(String thirdPartyName) { this.thirdPartyName = thirdPartyName; }

    public String getThirdPartyPolicyNumber() { return thirdPartyPolicyNumber; }
    public void setThirdPartyPolicyNumber(String thirdPartyPolicyNumber) { this.thirdPartyPolicyNumber = thirdPartyPolicyNumber; }

    public String getThirdPartyContact() { return thirdPartyContact; }
    public void setThirdPartyContact(String thirdPartyContact) { this.thirdPartyContact = thirdPartyContact; }

    public String getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(String severityLevel) { this.severityLevel = severityLevel; }

    public double getEstimatedLossAmount() { return estimatedLossAmount; }
    public void setEstimatedLossAmount(double estimatedLossAmount) { this.estimatedLossAmount = estimatedLossAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
