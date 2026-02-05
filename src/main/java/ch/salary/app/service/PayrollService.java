package ch.salary.app.service;

import ch.salary.app.model.AnnualCertificate;
import ch.salary.app.model.MonthlyPayroll;
import ch.salary.app.model.WorkDay;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PayrollService {

    private static final BigDecimal VACATION_RATE = new BigDecimal("0.0833");
    private static final BigDecimal EMPLOYER_ACCIDENT_RATE = new BigDecimal("0.012");
    private static final BigDecimal DEFAULT_HOURLY_RATE = new BigDecimal("30.00");

    private final Map<YearMonth, List<WorkDay>> workDaysByMonth = new HashMap<>();

    public void addWorkDay(int year, int month, WorkDay workDay) {
        YearMonth key = YearMonth.of(year, month);
        workDaysByMonth.computeIfAbsent(key, ignored -> new ArrayList<>()).add(workDay);
        workDaysByMonth.get(key).sort(Comparator.comparing(WorkDay::date));
    }

    public MonthlyPayroll calculateMonthlyPayroll(int year, int month) {
        YearMonth key = YearMonth.of(year, month);
        List<WorkDay> days = workDaysByMonth.getOrDefault(key, List.of());

        BigDecimal gross = days.stream()
                .map(day -> day.hoursWorked().multiply(DEFAULT_HOURLY_RATE))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal vacationCompensation = gross.multiply(VACATION_RATE);
        BigDecimal employerAccidentInsurance = gross.multiply(EMPLOYER_ACCIDENT_RATE);
        BigDecimal transportTotal = days.stream()
                .map(WorkDay::transportAllowance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal netToPay = gross
                .add(vacationCompensation)
                .add(transportTotal)
                .subtract(employerAccidentInsurance);

        return new MonthlyPayroll(
                month,
                year,
                DEFAULT_HOURLY_RATE,
                round(gross),
                round(vacationCompensation),
                round(employerAccidentInsurance),
                round(transportTotal),
                round(netToPay),
                days
        );
    }

    public AnnualCertificate generateAnnualCertificate(int year) {
        BigDecimal totalGross = BigDecimal.ZERO;
        BigDecimal totalVacation = BigDecimal.ZERO;
        BigDecimal totalEmployerInsurance = BigDecimal.ZERO;
        BigDecimal totalTransport = BigDecimal.ZERO;
        BigDecimal totalNet = BigDecimal.ZERO;

        for (int month = 1; month <= 12; month++) {
            MonthlyPayroll payroll = calculateMonthlyPayroll(year, month);
            totalGross = totalGross.add(payroll.grossSalary());
            totalVacation = totalVacation.add(payroll.vacationCompensation());
            totalEmployerInsurance = totalEmployerInsurance.add(payroll.employerAccidentInsurance());
            totalTransport = totalTransport.add(payroll.transportTotal());
            totalNet = totalNet.add(payroll.netToPay());
        }

        return new AnnualCertificate(
                year,
                round(totalGross),
                round(totalVacation),
                round(totalEmployerInsurance),
                round(totalTransport),
                round(totalNet)
        );
    }

    private BigDecimal round(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP);
    }
}
