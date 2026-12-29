package PracticeCement;

import PracticeCement.entity.Order;
import PracticeCement.service.*;
import PracticeCement.source.ChooseAdapter;
import PracticeCement.source.OrderSource;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Main {

    private static final BigDecimal PRICE_PER_KG = new BigDecimal("10.0");
    private static final int START_DISCOUNT = 50;
    private static final int DISCOUNT_STEP = 5;

    private static final Path INPUT_PATH = Path.of("discount_day_without_ext");
    private static final Path OUTPUT_PATH = Path.of("result.txt");

    public static void main(String[] args) {
        try {
            OrderSource source = new ChooseAdapter().choose(INPUT_PATH.toString());
            List<String> lines = new OrderFileReader().read(INPUT_PATH.toString());
            List<Order> orders = source.parse(lines);
            List<Order> sorted = new SortOfBid().sort(orders);
            Map<Order, Double> discounts =
                    new DiscountCounter(START_DISCOUNT, DISCOUNT_STEP).calculate(sorted);
            Map<Order, Double> costs =
                    new CostCounter(PRICE_PER_KG).count(discounts);
            Map<String, Double> totals =
                    new CompanyAgregator().aggregate(costs);

            new OrderFileWriter().write(totals, OUTPUT_PATH);

            for (Map.Entry<String, Double> entry : totals.entrySet()) {
                System.out.printf("%s - %.2f%n", entry.getKey(), entry.getValue());
            }

            System.out.println("\nРезультат записан в: " + OUTPUT_PATH.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Ошибка ввода-вывода: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка формата файла: " + e.getMessage());
        }
    }
}