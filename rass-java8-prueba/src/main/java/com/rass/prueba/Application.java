package com.rass.prueba;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Application {

    public static void main(String[] args) {
        ApplicationInputs inputs = ApplicationInputs.fromArgsOrConsole(args);

        String fileName = inputs.fileSafeFullName() + ".png";
        Path outputPath = Paths.get("output", fileName);

        QrCodeGenerator generator = new QrCodeGenerator();
        QrGenerationResult qr = generator.generatePng(inputs.fullName(), 320, 320, outputPath);

        System.out.println(qr.asciiRepresentation());

        SalaryCalculator calculator = new SalaryCalculator();
        SalaryBreakdown salary = calculator.calculateSalary(inputs.category(), inputs.baseSalary());

        System.out.println("Categoría: " + inputs.category());
        System.out.println("Salario base: " + salary.baseSalary().toHumanReadableCop());
        System.out.println("Comisión: " + salary.commissionAmount().toHumanReadableCop());
        System.out.println("Salario bruto: " + salary.grossSalary().toHumanReadableCop());
        System.out.println("Retención en la fuente: " + salary.withholdingTaxDiscount().toHumanReadableCop());
        System.out.println("Salud y pensión: " + salary.healthAndPensionDiscount().toHumanReadableCop());
        System.out.println("Salario neto: " + salary.netSalary().toHumanReadableCop());
        System.out.println("QR guardado en: " + outputPath.toAbsolutePath());
    }
}
