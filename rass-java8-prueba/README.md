# Prueba Técnica de Desarrollo (Java 8)

Requisitos implementados:
- Generación de imagen QR con nombre y apellido
- Impresión por System.out de una representación String del QR generado
- Cálculo de salario por categoría (A, B, C) usando BigDecimal

## Ejecutar en local (si tienes JDK 8 + Maven)
1) `mvn -q test`
2) `mvn -q package`
3) `java -jar target/prueba-java8-1.0.0.jar John Medina A`

El QR se guarda en: `output/qr.png`

## Ejecutar en un IDE online (recomendado)
- Replit: crea un Repl de Java, importa este proyecto como ZIP y ejecuta `mvn -q package` y luego el `java -jar ...`
- Gitpod: abre un repo con este proyecto y ejecuta los mismos comandos.


## Entrada por args o por consola
- Si ejecutas con 3 argumentos (Nombre Apellido Categoría), usa args.
- Si no pasas argumentos, el programa pide los datos por consola.
