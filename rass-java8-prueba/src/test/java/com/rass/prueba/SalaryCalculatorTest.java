package com.rass.prueba;

import org.junit.Assert;
import org.junit.Test;

import java.math.BigDecimal;

public class SalaryCalculatorTest {

    @Test
    public void calculatesCategoryA() {
        SalaryCalculator calculator = new SalaryCalculator();
        SalaryBreakdown breakdown = calculator.calculateSalary(EmployeeCategory.A);
        Assert.assertEquals(new BigDecimal("1014000.00"), breakdown.netSalary().asBigDecimal());
        Assert.assertEquals(new BigDecimal("1300000.00"), breakdown.grossSalary().asBigDecimal());
        Assert.assertEquals(new BigDecimal("130000.00"), breakdown.withholdingTaxDiscount().asBigDecimal());
        Assert.assertEquals(new BigDecimal("156000.00"), breakdown.healthAndPensionDiscount().asBigDecimal());
    }

    @Test
    public void calculatesCategoryB() {
        SalaryCalculator calculator = new SalaryCalculator();
        SalaryBreakdown breakdown = calculator.calculateSalary(EmployeeCategory.B);
        Assert.assertEquals(new BigDecimal("1056000.00"), breakdown.netSalary().asBigDecimal());
        Assert.assertEquals(new BigDecimal("1200000.00"), breakdown.grossSalary().asBigDecimal());
        Assert.assertEquals(new BigDecimal("0.00"), breakdown.withholdingTaxDiscount().asBigDecimal());
        Assert.assertEquals(new BigDecimal("144000.00"), breakdown.healthAndPensionDiscount().asBigDecimal());
    }

    @Test
    public void calculatesCategoryC() {
        SalaryCalculator calculator = new SalaryCalculator();
        SalaryBreakdown breakdown = calculator.calculateSalary(EmployeeCategory.C);
        Assert.assertEquals(new BigDecimal("968000.00"), breakdown.netSalary().asBigDecimal());
        Assert.assertEquals(new BigDecimal("1100000.00"), breakdown.grossSalary().asBigDecimal());
        Assert.assertEquals(new BigDecimal("0.00"), breakdown.withholdingTaxDiscount().asBigDecimal());
        Assert.assertEquals(new BigDecimal("132000.00"), breakdown.healthAndPensionDiscount().asBigDecimal());
    }
}
