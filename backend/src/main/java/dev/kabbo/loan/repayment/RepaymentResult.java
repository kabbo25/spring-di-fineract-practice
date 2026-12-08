package dev.kabbo.loan.repayment;

import java.math.BigDecimal;

/** How one payment was split across the loan's dues. */
public record RepaymentResult(
        BigDecimal payment,
        BigDecimal penalty,
        BigDecimal interest,
        BigDecimal principal,
        BigDecimal remaining) {
}
