package PracticeCement;

import java.util.LinkedHashMap;
import java.util.Map;

public class CompanyAgregator {

    public Map<String, Double> aggregate(Map<Order, Double> costs) {
        Map<String, Double> totals = new LinkedHashMap<>();

        for (Map.Entry<Order, Double> entry : costs.entrySet()) {
            String company = entry.getKey().getNameOfCompany();
            double cost = entry.getValue();

            totals.merge(company, cost, Double::sum);
        }

        return totals;
    }
}