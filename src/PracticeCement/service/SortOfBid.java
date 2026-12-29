package PracticeCement.service;

import PracticeCement.entity.Order;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortOfBid {
    public List<Order> sort(List<Order> orders) {
        List<Order> result = new ArrayList<>(orders);
        result.sort(Comparator.comparing(Order::getTimeOfBid).thenComparing(Order::getNameOfCompany));
        return result;
    }
}
