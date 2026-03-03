import java.util.Objects;

public class OrderItem implements Comparable<OrderItem> {
    private Dish dish;
    private int quantity;
    public OrderItem(Dish dish, int quantity) {
        this.dish = dish;
        this.quantity = quantity;
        if(this.quantity <= 0) throw new IllegalArgumentException("Negative or zero");
    }
    public OrderItem(Dish dish) {
        this.dish = dish;
        quantity = 1;
    }

    public Dish getDish() {
        return dish;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
        if(this.quantity <= 0) throw new IllegalArgumentException("Negative or zero");
    }

    @Override
    public String toString() {
        return String.format("%s x%d = %.2f", dish, quantity, dish.getPrize() * quantity);
    }

    @Override
    public int compareTo(OrderItem o) {
        if(quantity == o.quantity && dish == o.dish) return 0;
        return 1;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderItem orderItem = (OrderItem) o;
        return quantity == orderItem.quantity && Objects.equals(dish, orderItem.dish);
    }

    @Override
    public int hashCode() {
        return 7;
    }
}
