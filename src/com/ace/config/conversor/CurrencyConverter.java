package com.ace.config.conversor;

public interface CurrencyConverter {
    double convert(double amount, String from, String to);
}