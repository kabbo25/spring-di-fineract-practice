package dev.kabbo.loan.repayment;

import java.math.BigDecimal;

/**
 * Challenge 1 starting point — intentionally left as in the scenario.
 * Question: would you accept `new StandardRepaymentAllocator()` here in a production review?
 */
public class LoanRepaymentService {

    public RepaymentResult repay(Loan loan, BigDecimal payment) {

        StandardRepaymentAllocator allocator =
                new StandardRepaymentAllocator();

        return allocator.allocate(loan, payment);
    }
}
