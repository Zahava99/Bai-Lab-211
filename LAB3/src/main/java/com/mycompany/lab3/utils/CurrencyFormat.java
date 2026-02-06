package com.mycompany.lab3.utils;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyFormat {
    private static final NumberFormat USD_FORMAT = NumberFormat.getCurrencyInstance(Locale.US);

    //Format amount as USD currency
    public static String formatUSD(int amount) {
        return USD_FORMAT.format(amount);
    }

    // Format amount as USD currency string without symbol
    public static String formatAmount(int amount) {
        return String.format("%,d", amount);
    }
}
