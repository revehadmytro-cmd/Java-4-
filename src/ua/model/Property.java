package ua.model;

import ua.exceptions.InvalidDataException;

public class Property {
    private String address;
    private double price;
    private double area;

    // Конструктор з перевіркою даних
    public Property(String address, double price, double area) throws InvalidDataException {
        if (address == null || address.trim().isEmpty()) {
            throw new InvalidDataException("Адреса не може бути порожньою");
        }
        if (price <= 0) {
            throw new InvalidDataException("Ціна повинна бути більшою за 0 (отримано: " + price + ")");
        }
        if (area <= 0) {
            throw new InvalidDataException("Площа повинна бути більшою за 0");
        }

        this.address = address;
        this.price = price;
        this.area = area;
    }

    @Override
    public String toString() {
        return "Нерухомість [Адреса=" + address + ", Ціна=" + price + "$, Площа=" + area + "]";
    }
}