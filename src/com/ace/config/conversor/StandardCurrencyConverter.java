package com.ace.config.conversor;

import java.util.Map;

public class StandardCurrencyConverter implements CurrencyConverter {
    private final RateFetcher fetcher;
    private Map<String, Double> cachedRates; // caché en USD (una sola llamada al inicio)

    public StandardCurrencyConverter(RateFetcher fetcher) {
        this.fetcher = fetcher;
        loadCache();
    }

    private void loadCache() {
        try {
            cachedRates = fetcher.fetchRates("USD"); // base fija USD → fórmula universal
            System.out.println("✅ Tasas de cambio cargadas correctamente (base USD).");
        } catch (Exception e) {
            throw new RuntimeException("No se pudieron cargar las tasas: " + e.getMessage());
        }
    }

    @Override
    public double convert(double amount, String from, String to) {
        from = from.toUpperCase();
        to = to.toUpperCase();

        if (from.equals(to)) return amount;
        if (!cachedRates.containsKey(from) || !cachedRates.containsKey(to)) {
            throw new IllegalArgumentException("Moneda no soportada: " + (cachedRates.containsKey(from) ? to : from));
        }

        return amount * (cachedRates.get(to) / cachedRates.get(from));
    }
}