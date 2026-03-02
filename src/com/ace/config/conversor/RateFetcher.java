package com.ace.config.conversor;

import java.util.Map;

public abstract class RateFetcher {
    public abstract Map<String, Double> fetchRates(String conversionRates) throws Exception;
}
