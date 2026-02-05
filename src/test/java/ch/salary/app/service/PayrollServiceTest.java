package ch.salary.app.service;

import ch.salary.app.model.WorkDay;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class PayrollServiceTest {

    @Test
    void shouldCalculateMonthlyPayroll() {
        PayrollService payrollService = new PayrollService();
        payrollService.addWorkDay(2026, 1, new WorkDay(LocalDate.of(2026, 1, 6), new BigDecimal("4.0"), new BigDecimal("5.0")));
        payrollService.addWorkDay(2026, 1, new WorkDay(LocalDate.of(2026, 1, 20), new BigDecimal("3.0"), BigDecimal.ZERO));

        var result = payrollService.calculateMonthlyPayroll(2026, 1);

        assertThat(result.grossSalary()).isEqualByComparingTo("210.00");
        assertThat(result.vacationCompensation()).isEqualByComparingTo("17.49");
        assertThat(result.netToPay()).isEqualByComparingTo("229.97");
        assertThat(result.workDays()).hasSize(2);
    }
}
