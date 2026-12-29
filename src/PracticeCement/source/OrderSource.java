package PracticeCement.source;

import PracticeCement.entity.Order;

import java.util.List;

public interface OrderSource {
    List<Order> parse(List<String> lines);
}
