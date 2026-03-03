import java.util.*;
public class Order implements Payable {
    private static int NEXT_ID = 0;
    private int id;
    private List<OrderItem> items;
    private OrderStatus status;
    public Order() {
        status = OrderStatus.NEW;
        id = ++NEXT_ID;
        items = new ArrayList<>();
        System.out.printf("Order #%d [status=NEW]%n", id);
    }

    @Override
    public void pay() {
        if(status == OrderStatus.PAID) {
            throw new IllegalArgumentException("order already paid");
        }
        for(var el : items) {
            System.out.println("- " + el);
        }
        System.out.printf("Total: %.2f%n", getTotal());
        System.out.println();
        System.out.println("OK -> status=PAID");
        status = OrderStatus.PAID;
    }
    public void cancel() {
        if(status == OrderStatus.PAID){
            throw new IllegalArgumentException("order already paid");
        }
        status = OrderStatus.CANCELED;
    }
    private boolean Find(String target) {
        for(var el : items){
            if(el.getDish().getName().equals(target)) return true;
        }
        return false;
    }
    public void addDish(Dish dish, int quantity) {
        OrderItem i = new OrderItem(dish, quantity);
        if(!Find(i.getDish().getName())) items.add(i);
        else{
            int index;
            for(index = 0; index < items.size(); index++){
                if(items.get(index).equals(i)) items.get(index).setQuantity(i.getQuantity() + items.get(index).getQuantity());
            }
        }
    }
    public void addDish(OrderItem i) {
        if(!Find(i.getDish().getName())) items.add(i);
        else{
            int index;
            for(index = 0; index < items.size(); index++){
                boolean eq = items.get(index).getDish().getName().equals(i.getDish().getName()) &&
                        items.get(index).getDish().getPrize() == i.getDish().getPrize();
                if(eq) {
                    int q = i.getQuantity();
                    items.get(index).setQuantity(q + (eq ? 1 : 0));
                }
                else items.add(i);
            }
        }
    }
    public void removeDish(Dish dish, int quantity) {
        OrderItem i = new OrderItem(dish, quantity);
        int index;
        for(index = 0; index < items.size(); index++){
            if(items.get(index).getDish().getName().equals(i.getDish().getName())) break;
        }

        int q = items.get(index).getQuantity() - i.getQuantity();
        if(q > 1){
            items.get(index).setQuantity(q);
        }else{
            items.remove(i);
        }
    }
    public void removeDish(OrderItem i) {
        int index;
        for(index = 0; index < items.size(); index++){
            if(items.get(index).getDish().getName().equals(i.getDish().getName())) break;
        }
        int q = items.get(index).getQuantity() - i.getQuantity();
        if(q > 1){
            items.get(index).setQuantity(q);
        }else{
            items.remove(i);
        }
    }
    public double getTotal() {
        double total = 0;
        for(var el : items) {
            total += el.getDish().getPrize() * el.getQuantity();
        }
        return total;
    }
}
