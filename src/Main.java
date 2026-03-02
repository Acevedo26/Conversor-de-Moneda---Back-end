
import com.ace.config.conversor.CurrencyConverter;
import com.ace.config.conversor.ExchangeRateFetcher;
import com.ace.config.conversor.RateFetcher;
import com.ace.config.conversor.StandardCurrencyConverter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class ConversorMonedasApp {
    private static final List<String> MONEDAS = List.of("USD", "EUR", "GBP", "JPY", "BRL", "ARS", "MXN", "CRC");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    record Conversion(String from, String to, double montoOriginal, double montoConvertido, LocalDateTime fecha) {}

    private static final List<Conversion> historial = new ArrayList<>();
    private static final CurrencyConverter converter;

    static {
        RateFetcher fetcher = new ExchangeRateFetcher();
        converter = new StandardCurrencyConverter(fetcher);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("¡Bienvenido/a al Conversor de Monedas! 💱");
        System.out.println("========================================");

        while (true) {
            mostrarMenuPrincipal();
            int opcion = leerOpcion(scanner, 1, 3);

            switch (opcion) {
                case 1 -> realizarConversion(scanner);
                case 2 -> mostrarHistorial();
                case 3 -> {
                    System.out.println("¡Gracias por usar el conversor! 👋");
                    scanner.close();
                    return;
                }
            }
        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n¿Qué deseas hacer?");
        System.out.println("1. Realizar una conversión");
        System.out.println("2. Ver historial de conversiones");
        System.out.println("3. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void realizarConversion(Scanner scanner) {
        System.out.println("\nMonedas disponibles:");
        for (int i = 0; i < MONEDAS.size(); i++) {
            System.out.println((i + 1) + ". " + MONEDAS.get(i));
        }

        System.out.print("Elige moneda de origen (número): ");
        int idxOrigen = leerOpcion(scanner, 1, MONEDAS.size()) - 1;
        String from = MONEDAS.get(idxOrigen);

        System.out.print("Elige moneda de destino (número): ");
        int idxDestino;
        do {
            idxDestino = leerOpcion(scanner, 1, MONEDAS.size()) - 1;
            if (idxDestino == idxOrigen) System.out.println("❌ Elige una moneda diferente.");
        } while (idxDestino == idxOrigen);
        String to = MONEDAS.get(idxDestino);

        System.out.print("Ingrese el monto a convertir: ");
        double monto = scanner.nextDouble();

        try {
            double resultado = converter.convert(monto, from, to);
            System.out.printf("✅ %.2f %s = %.2f %s%n", monto, from, resultado, to);

            // Guardar en historial
            historial.add(new Conversion(from, to, monto, resultado, LocalDateTime.now()));
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println("Aún no hay conversiones en el historial.");
            return;
        }
        System.out.println("\n📜 Historial de conversiones:");
        for (Conversion c : historial) {
            System.out.printf("%s | %.2f %s → %.2f %s%n",
                    c.fecha().format(FORMATTER), c.montoOriginal(), c.from(), c.montoConvertido(), c.to());
        }
    }

    private static int leerOpcion(Scanner sc, int min, int max) {
        int op;
        while (true) {
            if (sc.hasNextInt()) {
                op = sc.nextInt();
                if (op >= min && op <= max) return op;
            } else {
                sc.next();
            }
            System.out.print("❌ Opción inválida. Intenta de nuevo: ");
        }
    }
}