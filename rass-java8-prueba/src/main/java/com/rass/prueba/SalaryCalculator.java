package com.rass.prueba;

import java.math.BigDecimal;

public final class SalaryCalculator {

    private static final Money DEFAULT_BASE_SALARY = Money.cop(1_000_000);

    private static final BigDecimal COMMISSION_A = new BigDecimal("0.30");
    private static final BigDecimal COMMISSION_B = new BigDecimal("0.20");
    private static final BigDecimal COMMISSION_C = new BigDecimal("0.10");

    private static final BigDecimal WITHHOLDING_TAX_A = new BigDecimal("0.10");
    private static final BigDecimal HEALTH_AND_PENSION = new BigDecimal("0.12");

    public SalaryBreakdown calculateSalary(EmployeeCategory category) {
        return calculateSalary(category, DEFAULT_BASE_SALARY);
    }

    public SalaryBreakdown calculateSalary(EmployeeCategory category, Money baseSalary) {

        BigDecimal commissionRate = commissionRateFor(category);

        Money commissionAmount = baseSalary.multiply(commissionRate);
        Money grossSalary = baseSalary.add(commissionAmount);

        Money healthAndPensionDiscount = grossSalary.multiply(HEALTH_AND_PENSION);

        Money withholdingTaxDiscount =
                category == EmployeeCategory.A
                        ? grossSalary.multiply(WITHHOLDING_TAX_A)
                        : Money.cop(0);

        Money netSalary = grossSalary
                .subtract(withholdingTaxDiscount)
                .subtract(healthAndPensionDiscount);

        return new SalaryBreakdown(
                baseSalary,
                commissionAmount,
                grossSalary,
                withholdingTaxDiscount,
                healthAndPensionDiscount,
                netSalary
        );
    }

    public Money calculateNetSalary(EmployeeCategory category) {
        return calculateSalary(category).netSalary();
    }

    public Money calculateNetSalary(EmployeeCategory category, Money baseSalary) {
        return calculateSalary(category, baseSalary).netSalary();
    }

    private BigDecimal commissionRateFor(EmployeeCategory category) {
        switch (category) {
            case A:
                return COMMISSION_A;
            case B:
                return COMMISSION_B;
            case C:
                return COMMISSION_C;
            default:
                throw new IllegalArgumentException("Categoría no soportada: " + category);
        }
    }
}