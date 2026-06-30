# SubroAI - Claim Triage Solution

## Overview

SubroAI is a miniature **capstone prototype** for a subrogation triage solution. It demonstrates an AI-like decision support system that helps insurance analysts prioritize and triage subrogation claims efficiently.

The system uses **structured rules and heuristics** to create an intelligent feel while keeping the implementation lightweight, demo-friendly, and maintainable.

## Technology Stack

- **Language**: Java 21
- **Framework**: Spring Boot 3.5.15
- **Persistence**: Spring Data JPA with Hibernate
- **Database**: H2 in-memory database
- **UI**: Thymeleaf templates with HTML/CSS
- **Build**: Maven

## Features

- **Priority Queue Display**: Shows claims ranked by subrogation opportunity score
- **Claim Management**: Create and manage new subrogation claims
- **Scoring Engine**: Assesses claims based on liability indicators, third-party involvement, and loss severity
- **Claim Details View**: Detailed view of individual claims with assessment reasoning
- **H2 Console**: Direct database access for inspection and testing
- **Human-in-the-Loop**: Analysts review and decide; the system prioritizes and explains

## Project Structure

```
src/
├── main/
│   ├── java/com/subroai/
│   │   ├── SubroAiApplication.java          # Spring Boot main application
│   │   ├── controller/ClaimController.java   # Web request handlers
│   │   ├── service/SubrogationScoringService.java  # Business logic & scoring
│   │   ├── model/Claim.java                 # JPA entity model
│   │   ├── repository/ClaimRepository.java   # Data access layer
│   │   └── config/DataLoader.java           # Demo data initialization
│   └── resources/
│       ├── application.properties           # Spring Boot configuration
│       ├── data.sql                         # Initial claim data
│       └── templates/
│           ├── index.html                   # Dashboard & claim entry form
│           └── claim-detail.html            # Individual claim view
└── test/                                     # Unit and integration tests
```

## Getting Started

### Prerequisites

- **Java 21** or later
- **Maven 3.6+**

### Running the Application

1. **Clone the repository** (if needed):
   ```bash
   cd /workspaces/subroai
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**:
   - **Local**: `http://localhost:8080`
   - **GitHub Codespace**: `https://[your-codespace-url]-8080.app.github.dev/`

### Using H2 Console

The application includes an embedded H2 console for database inspection:

- **URL**: `/h2-console` (e.g., `https://[your-codespace-url]-8080.app.github.dev/h2-console`)
- **Username**: `sa` (default)
- **Password**: (leave blank)
- **Database URL**: `jdbc:h2:mem:subroai;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`

Query claims:
```sql
SELECT * FROM CLAIM ORDER BY ID DESC;
```

## Key Workflows

### Adding a New Claim

1. Navigate to the **"Add New Claim"** form on the dashboard
2. Fill in required fields:
   - **Claimant Name**: Name of the person filing the claim
   - **Loss Date**: Date the loss occurred (YYYY-MM-DD)
   - **Loss Description**: Brief description of what happened
   - **Liability Indicator**: Select the liability signal (Third Party / No Fault / Partial / Unknown)
   - **Third Party Involved**: Indicate if another party is involved
   - **Severity Level**: Analyst-assigned severity (Low / Medium / High)
   - **Estimated Loss Amount (₹)**: Loss amount in Indian rupees
3. Click **"Add Claim"**
4. The claim is automatically assigned a claim number (CLM-1004, CLM-1005, etc.)
5. Claims are persisted to the H2 database and immediately appear in the Priority Queue

### Viewing Claims

1. Navigate to the **Priority Queue** section on the dashboard
2. Claims are ranked by **subrogation opportunity score**
3. Click **"Open"** on any claim to view detailed assessment reasoning

## Configuration

Edit `src/main/resources/application.properties` to customize:

```properties
# Database
spring.datasource.url=jdbc:h2:mem:subroai;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update         # Auto-create schema on startup
spring.jpa.show-sql=true                     # Log SQL queries

# H2 Console
spring.h2.console.enabled=true               # Enable H2 web console
spring.h2.console.path=/h2-console           # Console path
spring.h2.console.settings.web-allow-others=true  # Allow remote access
```

## Testing

Run the test suite:
```bash
mvn test
```

Test coverage includes:
- **ClaimControllerTest**: HTTP endpoint validation
- **ClaimControllerForwardedHeaderTest**: Proxy header handling
- **SubrogationScoringServiceTest**: Scoring algorithm verification

## Demo Experience

This prototype is optimized for **live demo presentations**:

✅ **Simple, clear UI** – Easy to explain and demonstrate  
✅ **Pre-loaded sample data** – Claims CLM-1001, CLM-1002, CLM-1003 auto-populate on first load  
✅ **Interactive form** – Add claims in real-time during the demo  
✅ **Prioritization logic** – Shows AI-like decision support without live LLM calls  
✅ **H2 console access** – Let stakeholders query the database directly  

## Implementation Notes

- **No live LLM integration**: Uses rule-based scoring for predictability in demos
- **In-memory database**: Data resets on app restart; ideal for reproducible demos
- **Lightweight stack**: Minimal dependencies, fast startup, easy to explain
- **Currency**: All monetary values use Indian rupees (₹)

## Design Guidelines

- Favor **clarity** and **demo value** over complexity
- Keep the architecture **easy to explain** to non-technical stakeholders
- Maintain **human-in-the-loop** explicitly: analysts decide, system advises
- Frame as **decision support**, not full automation

## Future Enhancements

Potential additions for future iterations:
- Persistent database (PostgreSQL, MySQL) for production use
- API endpoints for system integration
- Historical analytics and reporting
- Advanced ML-based scoring models
- Role-based access control for multi-analyst teams

## Contributing

For development updates:
1. Make changes to source files
2. Run tests: `mvn test`
3. Rebuild: `mvn clean install`
4. Restart the application for changes to take effect

## License

This is a capstone prototype project.