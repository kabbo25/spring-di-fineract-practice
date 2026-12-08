package dev.kabbo.loan.repayment;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class LoanRepaymentServiceTest {

    @Test
    void paysPenaltyThenInterestThenPrincipal() {
        Loan loan = new Loan(bd(8000), bd(1200), bd(300));

        RepaymentResult result = new LoanRepaymentService().repay(loan, bd(5000));

        assertThat(result.penalty()).isEqualByComparingTo("300");
        assertThat(result.interest()).isEqualByComparingTo("1200");
        assertThat(result.principal()).isEqualByComparingTo("3500");
        assertThat(result.remaining()).isEqualByComparingTo("0");
    }

    private static BigDecimal bd(int v) {
        return BigDecimal.valueOf(v);
    }
}
