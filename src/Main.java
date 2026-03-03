
public class Main {
    public static void main(String[] args) {
        try{
            Order order = new Order();
            order.addDish(new Dish("Pizza", 6.0), 1);
            order.addDish(new OrderItem(new Dish("Pizza", 6.0), 1));
            order.addDish(new Dish("Tea", 1.5), 1);
            order.addDish(new Dish("Tea", 1.5), 1);
            order.removeDish(new Dish("Tea", 1.5), 1);
            order.pay();
            order.cancel();
            order.pay();
        }catch(IllegalArgumentException e){
            System.out.printf("ERROR (%s)", e.getMessage());
        }
    }
}