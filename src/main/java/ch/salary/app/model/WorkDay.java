package ch.salary.app.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record WorkDay(LocalDate date, BigDecimal hoursWorked, BigDecimal transportAllowance) {
}
