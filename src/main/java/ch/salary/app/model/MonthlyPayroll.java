package ch.salary.app.model;

import java.math.BigDecimal;
import java.util.List;

public record MonthlyPayroll(
        int month,
        int year,
        BigDecimal hourlyRate,
        BigDecimal grossSalary,
        BigDecimal vacationCompensation,
        BigDecimal employerAccidentInsurance,
        BigDecimal transportTotal,
        BigDecimal netToPay,
        List<WorkDay> workDays
) {
}
