package com.rass.prueba;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

public final class ApplicationInputs {

    private final String firstName;
    private final String lastName;
    private final EmployeeCategory category;
    private final Money baseSalary;

    private ApplicationInputs(String firstName, String lastName, EmployeeCategory category, Money baseSalary) {
        this.firstName = requireNonBlank(firstName, "firstName");
        this.lastName = requireNonBlank(lastName, "lastName");
        this.category = category;
        this.baseSalary = baseSalary;
    }

    public static ApplicationInputs fromArgsOrConsole(String[] args) {
        if (args != null && args.length >= 3) {
            return fromArgs(args);
        }
        return fromConsole(new Scanner(System.in));
    }

    private static ApplicationInputs fromArgs(String[] args) {
        String first = args[0];
        String last = args[1];
        EmployeeCategory category = EmployeeCategory.from(args[2]);
        Money baseSalary = args.length >= 4
                ? Money.of(new BigDecimal(args[3]))
                : Money.cop(1_000_000);
        return new ApplicationInputs(first, last, category, baseSalary);
    }

    private static ApplicationInputs fromConsole(Scanner scanner) {
        String first = readNonBlank(scanner, "Nombre: ");
        String last = readNonBlank(scanner, "Apellido: ");
        EmployeeCategory category = readCategory(scanner, "Categoría (A, B, C): ");
        Money baseSalary = readOptionalBaseSalary(scanner);
        return new ApplicationInputs(first, last, category, baseSalary);
    }

    private static Money readOptionalBaseSalary(Scanner scanner) {
        System.out.print("¿Desea modificar el salario base? (S/N): ");
        String answer = scanner.nextLine();
        if (answer != null && answer.trim().equalsIgnoreCase("S")) {
            System.out.print("Ingrese salario base: ");
            String value = scanner.nextLine();
            return Money.of(new BigDecimal(value));
        }
        return Money.cop(1_000_000);
    }

    public String fullName() {
        return firstName.trim() + " " + lastName.trim();
    }

    public String fileSafeFullName() {
        return (firstName.trim() + "-" + lastName.trim())
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9-]", "");
    }

    public EmployeeCategory category() {
        return category;
    }

    public Money baseSalary() {
        return baseSalary;
    }

    private static String readNonBlank(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            if (value != null && !value.trim().isEmpty()) {
                return value;
            }
        }
    }

    private static EmployeeCategory readCategory(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine();
            try {
                return EmployeeCategory.from(value);
            } catch (IllegalArgumentException ignored) {
            }
        }
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " no puede ser vacío");
        }
        return value;
    }
}
