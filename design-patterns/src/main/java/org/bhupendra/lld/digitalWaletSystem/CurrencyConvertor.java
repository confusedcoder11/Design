package org.bhupendra.lld.digitalWaletSystem;


import java.util.HashMap;
import java.util.Map;

public class CurrencyConvertor {
    private static final Map<String,Double> exchangeRates=new HashMap<String,Double>();

    static {
        exchangeRates.put("USD_INR",87.0);
        exchangeRates.put("EUR_INR",92.0);
        exchangeRates.put("INR_USD",0.01149425287);
        exchangeRates.put("INR_EUR",0.01086956522);
    }

    public static Double getConvertedAmount(Currency from, Currency to, Double amount) {
        if(from==to) return amount;
        String combinedCurrency= from.name()+"_"+to.name();
        if(!exchangeRates.containsKey(combinedCurrency)) {
            throw new IllegalArgumentException("Invalid currency convertion: "+combinedCurrency);
        }
        return exchangeRates.get(combinedCurrency)*amount;
    }
}
