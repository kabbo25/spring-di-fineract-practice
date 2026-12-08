# Spring DI practice — Loan Repayment Allocation

A practice repo for learning Dependency Injection step by step, using a simplified
version of a real core-banking problem: **loan repayment allocation** (inspired by
[Apache Fineract](https://github.com/apache/fineract)'s `transactionProcessingStrategy`).

> Teaching model only. `LoanRepaymentService`, the amounts and the rule are simplified.
> They are not Fineract's real classes or algorithm.

## Stack

| Part       | Tech                                      |
|------------|-------------------------------------------|
| `backend/` | Java 25, Spring Boot 4.2, Maven           |
| `frontend/`| Next.js 16, React 19, TypeScript, Tailwind, pnpm |

## Run

```bash
# backend (needs JDK 25)
cd backend && ./mvnw test
./mvnw spring-boot:run          # http://localhost:8080

# frontend
cd frontend && pnpm install && pnpm dev   # http://localhost:3000
```

## Starting requirement

```text
Principal due : 8,000 BDT
Interest due  : 1,200 BDT
Penalty due   :   300 BDT
Payment       : 5,000 BDT
```

Rule: **penalty → interest → principal**.

```text
Penalty   :   300
Interest  : 1,200
Principal : 3,500
Remaining :     0
```

Code: `backend/src/main/java/dev/kabbo/loan/repayment/`

## Roadmap

- [ ] 1. Object creation ownership: should `LoanRepaymentService` create its own allocator?
- [ ] 2. Dependency boundary: which part is business logic, and which is a collaborator?
- [ ] 3. DIP vs DI vs IoC
- [ ] 4. Field injection
- [ ] 5. Setter injection
- [ ] 6. Constructor injection
- [ ] 7. Spring resolution mechanics: candidates, ambiguity, qualifiers
- [ ] 8. Production trade-offs: many financial policies, test isolation, wiring errors

## Challenge 1

`LoanRepaymentService` does `new StandardRepaymentAllocator()` inside `repay()`.
The code meets today's requirement and has no bug. Spring isn't used yet.

In a production review, looking only at the current requirement, would you accept it
or change the design? Explain where each class's responsibility should end.

Write your answer in `answers/01-object-creation.md`.
