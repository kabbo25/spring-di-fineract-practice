package dev.kabbo.loan.repayment;

import java.math.BigDecimal;

/** Simplified loan state (teaching model, not Fineract's real Loan entity). */
public record Loan(BigDecimal principalDue, BigDecimal interestDue, BigDecimal penaltyDue) {
}
