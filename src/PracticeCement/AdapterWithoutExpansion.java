package PracticeCement;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class AdapterWithoutExpansion implements OrderSource{
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");



    @Override
    public List<Order> parse(List<String> lines) {
        List<Order> orders = new ArrayList<>();
        for (String line : lines) {
            if (line == null || line.isBlank()) {
                continue;
            }
            String[] pieces = line.split("#");
            if (pieces.length != 3) {
                continue;
            }
            try {
                LocalDateTime timeOfBid = LocalDateTime.parse(pieces[0], FORMATTER);
                String nameOfCompany = pieces[1];
                int kg = Integer.parseInt(pieces[2]);
                orders.add(new Order(timeOfBid, nameOfCompany, kg));
            } catch (DateTimeParseException | NumberFormatException e) {
                continue;
            }
        }
        return orders;
    }
}
