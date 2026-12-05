Here is the project specification, written purely as technical instructions without any introductory or concluding
remarks.

***

# **CRITICAL PROJECT: Order Management System**

**Objective:** To build a reference Microservice API emphasizing **Robustness, Security, and Performance**. This
system must serve as a benchmark for quality implementation in all future projects. Superficial features are
insufficient; integrity and scalability are mandatory.

## ⚙️ Technology Stack Mandate

* **Core Framework:** Spring Boot (Latest Stable Version).
* **Architecture:** RESTful API (Strict adherence to API contract integrity).
* **Database:** PostgreSQL (Mandatory requirement for Query Optimization).
* **Security:** Spring Security (Strict implementation of JWT for Authentication and Role-Based Access Control).
* **Design Pattern:** Domain-Driven Design (DDD) for clear separation of Business Logic from Infrastructure.

## 📝 Functional Requirements (Scope)

The API must expose the following core functionalities for Order Management:

1. **Order Creation `POST /orders`):** Must handle rigorous input validation before processing.
2. **Order Retrieval `GET /orders/{id}`):** Access must be strictly controlled via Authorization checks.
3. **Order Update `PUT /orders/{id}`):** Modification operations must update status based on defined business
   rules.
4. **Order Deletion `DELETE /orders/{id}`):** Destructive operations must be subject to multi-level access
   control checks.

## 🛡️ Quality Requirements (Mandatory Focus Areas)

Code quality must be assessed against these three pillars:

### R1: Robustness (SOLID Principles & DDD)
* **Logic Isolation:** Business logic **MUST NOT** reside in the Controller layer. Logic must be encapsulated in
  clearly defined Domain Models.
* **Rigorous Validation:** All incoming input must be validated at the highest level. Invalid data is
  unacceptable.
* **Transaction Integrity:** State-changing operations must be managed within strict transaction
  boundaries to ensure data integrity.

### R2: Security (Access Control)
* **Authentication:** All requests must be authenticated via JWT token verification. No access without valid
  credentials.
* **Granular Authorization:** Access to endpoints (especially destructive actions) must be strictly controlled
  based on user roles. Default access must be denied.

### R3: Performance (Efficiency)
* **Efficient Querying:** All database interactions must utilize the most efficient SQL constructs. **Avoid N+1
  Query patterns** under any circumstances. Minimize latency on all endpoint responses.

## ✅ Acceptance Criteria (Go/No-Go)

The project will only be accepted if:
1 All four core operations (Create, Read, Update, Delete) are implemented correctly.
2 Business logic is correctly separated from infrastructure code.
3 Security mechanisms are fully implemented and testable (Authorization checks are functional).
4 Database queries are demonstrably optimized for speed.

**INSTRUCTION:** Begin the design phase immediately by defining the **Domain Model structure** before writing any
Controller or Repository code. Logic isolation is the primary directive.