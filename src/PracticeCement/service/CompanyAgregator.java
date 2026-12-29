package PracticeCement.service;

import PracticeCement.entity.Order;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class CompanyAgregator {

    public Map<String, BigDecimal> aggregate(Map<Order, BigDecimal> costs) {
        Map<String, BigDecimal> totals = new LinkedHashMap<>();

        for (Map.Entry<Order, BigDecimal> entry : costs.entrySet()) {
            String company = entry.getKey().getNameOfCompany();
            BigDecimal cost = entry.getValue();

            totals.merge(company, cost, BigDecimal::add);
        }

        return totals;
    }
}