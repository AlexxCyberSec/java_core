package PracticeCement;

import java.util.List;

public interface OrderSource {
    List<Order> parse(List<String> lines);
}
