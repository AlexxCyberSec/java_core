package PracticeCement.service;

import PracticeCement.entity.Order;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;

public class CostCounter {

    private final BigDecimal pricePerKg;

    public CostCounter(BigDecimal pricePerKg) {
        this.pricePerKg = pricePerKg;
    }

    public Map<Order, BigDecimal> count(Map<Order, BigDecimal> discounts) {
        Map<Order, BigDecimal> result = new LinkedHashMap<>();

        for (Map.Entry<Order, BigDecimal> entry : discounts.entrySet()) {
            Order order = entry.getKey();
            BigDecimal discount = entry.getValue();

            BigDecimal kg = BigDecimal.valueOf(order.getKg());
            BigDecimal multiplier = BigDecimal.ONE.subtract(discount);
            BigDecimal cost = kg.multiply(pricePerKg).multiply(multiplier);

            result.put(order, cost);
        }

        return result;
    }
}