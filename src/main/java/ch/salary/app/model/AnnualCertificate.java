package ch.salary.app.model;

import java.math.BigDecimal;

public record AnnualCertificate(
        int year,
        BigDecimal totalGross,
        BigDecimal totalVacationCompensation,
        BigDecimal totalEmployerAccidentInsurance,
        BigDecimal totalTransportAllowance,
        BigDecimal totalNetPaid
) {
}
