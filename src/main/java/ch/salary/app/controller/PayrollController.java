package ch.salary.app.controller;

import ch.salary.app.model.WorkDay;
import ch.salary.app.model.WorkDayInput;
import ch.salary.app.service.PayrollService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.time.LocalDate;

@Controller
public class PayrollController {

    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    @GetMapping("/")
    public String home(Model model, @RequestParam(defaultValue = "2026") int year,
                       @RequestParam(defaultValue = "1") int month) {
        model.addAttribute("workDayInput", defaultInput(month, year));
        model.addAttribute("monthlyPayroll", payrollService.calculateMonthlyPayroll(year, month));
        model.addAttribute("annualCertificate", payrollService.generateAnnualCertificate(year));
        return "index";
    }

    @PostMapping("/workdays")
    public String addWorkDay(@Valid @ModelAttribute WorkDayInput workDayInput, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("monthlyPayroll", payrollService.calculateMonthlyPayroll(workDayInput.getYear(), workDayInput.getMonth()));
            model.addAttribute("annualCertificate", payrollService.generateAnnualCertificate(workDayInput.getYear()));
            return "index";
        }

        WorkDay workDay = new WorkDay(
                workDayInput.getDate(),
                workDayInput.getHoursWorked(),
                workDayInput.getTransportAllowance() == null ? BigDecimal.ZERO : workDayInput.getTransportAllowance()
        );

        payrollService.addWorkDay(workDayInput.getYear(), workDayInput.getMonth(), workDay);
        return "redirect:/?year=" + workDayInput.getYear() + "&month=" + workDayInput.getMonth();
    }

    private WorkDayInput defaultInput(int month, int year) {
        WorkDayInput input = new WorkDayInput();
        input.setMonth(month);
        input.setYear(year);
        input.setDate(LocalDate.now());
        input.setHoursWorked(new BigDecimal("4.00"));
        input.setTransportAllowance(BigDecimal.ZERO);
        return input;
    }
}
