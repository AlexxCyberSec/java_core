package PracticeCement.service;

import PracticeCement.entity.Order;

import java.math.BigDecimal;
import java.math.RoundingMode;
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

    public Map<Order, BigDecimal> calculate(List<Order> orders) {
        Map<Order, BigDecimal> result = new LinkedHashMap<>();
        BigDecimal hundred = BigDecimal.valueOf(100);

        for (int i = 0; i < orders.size(); i++) {
            int discountPercent = start - i * step;
            if (discountPercent < 0) {
                discountPercent = 0;
            }
            BigDecimal discount = BigDecimal.valueOf(discountPercent)
                    .divide(hundred, 4, RoundingMode.HALF_UP);
            result.put(orders.get(i), discount);
        }

        return result;
    }
}