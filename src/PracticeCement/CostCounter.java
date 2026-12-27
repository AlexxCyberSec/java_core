package PracticeCement;

import java.util.LinkedHashMap;
import java.util.Map;

public class CostCounter {

    private final double pricePerKg;

    public CostCounter(double pricePerKg) {
        this.pricePerKg = pricePerKg;
    }

    public Map<Order, Double> count(Map<Order, Double> discounts) {
        Map<Order, Double> result = new LinkedHashMap<>();

        for (Map.Entry<Order, Double> entry : discounts.entrySet()) {
            Order order = entry.getKey();
            double discount = entry.getValue();

            double cost = order.getKg() * pricePerKg * (1 - discount);
            result.put(order, cost);
        }

        return result;
    }
}
