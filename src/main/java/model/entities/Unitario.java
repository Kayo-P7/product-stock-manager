package model.entities;

public class Unitario {
    private String name;
    private Double value;
    private Integer quantity;

    public Unitario() {
    }

    public Unitario(String name, Double value, Integer quantity) {
        this.name = name;
        this.value = value;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double value() {
        return value * quantity;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                String.format(" Values: %.2f", value) +
                " Quantity: " + quantity +
                String.format(" Value total: %.2f", value());
    }
}
