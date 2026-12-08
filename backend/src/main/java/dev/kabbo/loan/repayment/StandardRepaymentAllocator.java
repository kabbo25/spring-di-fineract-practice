package dev.kabbo.loan.repayment;

import java.math.BigDecimal;

/** Business rule: penalty -> interest -> principal. */
public class StandardRepaymentAllocator {

    public RepaymentResult allocate(Loan loan, BigDecimal payment) {
        BigDecimal left = payment;

        BigDecimal penalty = left.min(loan.penaltyDue());
        left = left.subtract(penalty);

        BigDecimal interest = left.min(loan.interestDue());
        left = left.subtract(interest);

        BigDecimal principal = left.min(loan.principalDue());
        left = left.subtract(principal);

        return new RepaymentResult(payment, penalty, interest, principal, left);
    }
}
