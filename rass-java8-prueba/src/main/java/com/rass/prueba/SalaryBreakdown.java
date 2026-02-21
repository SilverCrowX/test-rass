package com.rass.prueba;

public final class SalaryBreakdown {

    private final Money baseSalary;
    private final Money commissionAmount;
    private final Money grossSalary;
    private final Money withholdingTaxDiscount;
    private final Money healthAndPensionDiscount;
    private final Money netSalary;

    public SalaryBreakdown(
            Money baseSalary,
            Money commissionAmount,
            Money grossSalary,
            Money withholdingTaxDiscount,
            Money healthAndPensionDiscount,
            Money netSalary
    ) {
        this.baseSalary = baseSalary;
        this.commissionAmount = commissionAmount;
        this.grossSalary = grossSalary;
        this.withholdingTaxDiscount = withholdingTaxDiscount;
        this.healthAndPensionDiscount = healthAndPensionDiscount;
        this.netSalary = netSalary;
    }

    public Money baseSalary() {
        return baseSalary;
    }

    public Money commissionAmount() {
        return commissionAmount;
    }

    public Money grossSalary() {
        return grossSalary;
    }

    public Money withholdingTaxDiscount() {
        return withholdingTaxDiscount;
    }

    public Money healthAndPensionDiscount() {
        return healthAndPensionDiscount;
    }

    public Money netSalary() {
        return netSalary;
    }
}
