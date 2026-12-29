package PracticeCement.entity;

import java.time.LocalDateTime;

public class Order {

    private final LocalDateTime timeOfBid;
    private final String nameOfCompany;
    private final int kg;

    public Order(LocalDateTime timeOfBid, String nameOfCompany, int kg) {
        this.timeOfBid = timeOfBid;
        this.nameOfCompany = nameOfCompany;
        this.kg = kg;
    }

    public LocalDateTime getTimeOfBid() {
        return timeOfBid;
    }

    public String getNameOfCompany() {
        return nameOfCompany;
    }

    public int getKg() {
        return kg;
    }

    @Override
    public String toString() {
        return getNameOfCompany() + " | " + getTimeOfBid() + " | " + getKg();
    }
}
