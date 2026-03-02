package com.ace.config.conversor;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public record ExchangeRateResponse(
        String result,
        String base_code,
        @SerializedName("conversion_rates") Map<String, Double> conversionRates
) {}