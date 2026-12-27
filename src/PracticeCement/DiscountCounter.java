package PracticeCement;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DiscountCounter {
    private final int start;
    private final int step;

    public DiscountCounter(int start, int step) {
        this.start = start;
        this.step = step;
    }
    public Map<Order, Double> calculate(List<Order> orders) {
        Map<Order, Double> result = new LinkedHashMap<>();

        for (int i = 0; i < orders.size(); i++) {
            int discountPercent = start - i * step;
            if (discountPercent < 0) {
                discountPercent = 0;
            }
            double discount = discountPercent / 100.0;
            result.put(orders.get(i), discount);
        }

        return result;
    }
}
