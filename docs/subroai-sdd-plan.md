# SubroAI Capstone Plan

## 1. Problem Analysis

Subrogation is the process of recovering claim costs from a third party who caused the loss. In Property & Casualty claims, this is often a high-value but under-managed area because teams rely on manual review, fragmented data, inconsistent prioritization, and delayed follow-up.

### Core business problem
- Recoverable dollars are missed or delayed because claims are not consistently screened for subrogation potential.
- Teams face backlog, limited time, and inconsistent evaluation criteria.
- High-severity claims and legal complexity increase the cost of poor recovery discipline.

### Why this matters
- Lost recoveries reduce cash flow and profitability.
- Delays increase litigation and legal cost.
- Weak subrogation performance directly affects loss ratio and carrier margins.

### Problem statement to solve
Create an AI-assisted solution that helps claims teams identify, prioritize, and act on subrogation opportunities faster and more consistently.

---

## 2. Recommended Solution Idea

### Product concept: SubroAI
SubroAI is an AI-like subrogation triage and opportunity management prototype for claims teams.

### What it does
- Ingests claim and loss information.
- Identifies likely subrogation candidates.
- Scores each case by recoverability and business value.
- Generates a concise explanation of why the case matters.
- Recommends next actions for the claims analyst.
- Presents a prioritized queue for human review.
- Gives the experience of an AI-assisted workflow through structured reasoning and polished outputs.

### Why this is a strong capstone
- It solves a real business pain point.
- It is practical and demo-friendly.
- It can show clear AI-like value without requiring a full enterprise platform.
- It can be built as a focused MVP with meaningful impact.

### Design principle
Use intelligent assistance as a prototype experience, not as an autonomous decision-maker. Human review remains in the loop for final action.

---

## 3. MVP Scope

To keep the project realistic and presentation-friendly, the MVP should focus on the following.

### In scope
- Upload or enter claim data.
- Detect potential subrogation opportunities.
- Score cases using a simple rule-based + AI-assisted logic.
- Generate rationale and recommended next steps.
- Show a ranked work queue for analysts.
- Maintain audit history of AI-generated recommendations.

### Out of scope for MVP
- Full legal case management.
- Full integration with carrier core systems.
- Real-time external data feeds.
- Complex settlement negotiation workflows.
- End-to-end claims payment automation.

---

## 4. Suggested Architecture

### Recommended stack
- Language: Java 21
- Framework: Spring Boot 3.5.15
- API layer: REST APIs
- Persistence: H2 in-memory database
- Data access: Spring Data JPA
- UI: lightweight web UI using Thymeleaf for speed, or a simple React frontend if the team prefers a richer experience
- AI integration: Out of scope for this prototype
- Containerization: Out of scope for this prototype

### High-level architecture
1. Input layer
   - Claim data upload or manual entry
   - Sample CSV/JSON claim records

2. Application layer
   - Claim intake service
   - Opportunity scoring service
   - AI summarization service
   - Recommendation engine

3. Data layer
   - Claims repository
   - Case decision repository
   - Audit log repository

4. Presentation layer
   - Dashboard for prioritized subrogation cases
   - Case detail view with AI-generated insights

### Suggested workflow
- A claim enters the system.
- The system evaluates known indicators such as liability, third-party fault, policy conditions, and severity.
- The prototype generates a short business explanation and recommended action using rule-based logic and structured heuristics to create an AI-like experience.
- Monetary values should be presented in Indian rupees (₹) for the demo context.
- The analyst reviews and marks the case as accepted, rejected, or escalated.

---

## 5. Functional Requirements

### FR1: Claim intake
The system shall accept claim data from file upload or manual input.

### FR2: Opportunity detection
The system shall identify potential subrogation cases from provided claim attributes.

### FR3: Scoring
- The system shall assign a priority score based on recoverability, case value, and urgency, capped at 100.

### FR4: Explanation generation
The system shall generate a human-readable explanation of why a claim is a candidate.

### FR5: Recommendation engine
The system shall recommend the next best action for the analyst.

### FR6: Review workflow
The system shall support analyst review and decision capture.

### FR7: Auditability
The system shall store a history of generated suggestions and analyst decisions.

---

## 6. Non-Functional Requirements

- Performance: scoring and explanation generation should complete within a few seconds for a small batch of claims.
- Reliability: the application should handle invalid input gracefully.
- Security: avoid storing sensitive personal or legal data beyond the demo scope.
- Explainability: AI output must be understandable and traceable.
- Usability: the interface should be simple enough for a live demo.

---

## 7. Data Model (MVP)

### Claim
- id
- claimNumber
- claimantName
- lossDate
- lossDescription
- liabilityIndicator
- thirdPartyInvolved
- severityLevel
- estimatedLossAmount
- status

### SubrogationCase
- id
- claimId
- opportunityScore
- recommendedAction
- aiSummary
- priorityLevel
- decisionStatus
- createdAt
- updatedAt

### AnalystReview
- id
- caseId
- reviewerName
- decision
- comments
- reviewedAt

---

## 8. SDD Execution Plan

### Phase 1: Specification and alignment
- Finalize the business problem statement.
- Define the MVP scope.
- Write user stories and acceptance criteria.
- Decide the demo data format.

### Phase 2: Architecture and design
- Choose the exact Spring Boot version.
- Define API contracts.
- Create the domain model.
- Define the AI integration approach.

### Phase 3: Prototype implementation
- Build the Spring Boot skeleton.
- Implement claim intake and persistence using H2.
- Implement scoring logic.
- Implement explanation and recommendation generation using structured rules.

### Phase 4: User experience and demo readiness
- Build a simple dashboard.
- Add analyst review workflow.
- Prepare sample data and screenshots.

### Phase 5: Presentation and showcase prep
- Prepare the five-slide presentation.
- Create a short demo flow.
- Capture evidence of AI usage and business impact.

---

## 9. Implementation Approach

### Recommended approach for this capstone
Use a layered implementation approach:
1. Build the core domain and API first.
2. Add simple rule-based scoring before AI integration.
3. Add AI only where it adds clear value, such as explanation and recommendation generation.
4. Keep the UI simple and focused on demo value.

### Why this is the best path
- It reduces complexity.
- It gives a working prototype quickly.
- It makes the intelligent assistance visible and easy to explain.
- It fits the capstone objective of demonstrating practical impact.

---

## 10. Suggested Demo Flow

1. Load a sample batch of claims.
2. Show how SubroAI scores and ranks them.
3. Open a high-priority case.
4. Show the AI-generated explanation and next action.
5. Demonstrate the analyst review decision.

---

## 11. Presentation Storyline for the 5 Slides

### Slide 1: Context and Why Now
- Subrogation recovery leakage is a growing problem in P&C claims.
- Manual processes and backlog create missed opportunities.

### Slide 2: Current Challenges and Gaps
- Slow review cycles.
- Inconsistent prioritization.
- Limited ability to assess recoverability quickly.

### Slide 3: Vision and Future State
- Faster recovery identification.
- Better analyst productivity.
- Higher recovery discipline and cash flow improvement.

### Slide 4: Solution Overview
- Rule-based claim triage.
- Opportunity scoring.
- Recommendation generation.
- Analyst review workflow.

### Slide 5: Business Flow and Role of AI
- End-to-end flow from claim intake to analyst action.
- Where the prototype adds value: ranking, explanation, and recommendation.
- Where humans remain in control: decision and escalation.
- The experience is intentionally AI-like through guided reasoning and structured outputs, even without live LLM integration.

---

## 12. Immediate Next Step

The next step is to convert this plan into a formal specification pack:
- product requirements document
- user stories
- API design draft
- initial backlog

Implementation should begin only after this plan is reviewed and approved.
